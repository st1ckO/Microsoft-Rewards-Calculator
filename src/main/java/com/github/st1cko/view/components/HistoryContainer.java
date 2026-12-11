package com.github.st1cko.view.components;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;

import com.github.st1cko.model.History;
import com.github.st1cko.model.TreeNode;
import com.github.st1cko.util.CustomActionEvent;
import com.github.st1cko.util.UiUtils;
import com.github.st1cko.view.components.helpers.Spacer;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeTableColumn;
import javafx.scene.control.TreeTableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class HistoryContainer extends VBox {
    private final History history;
    private TreeTableView<TreeNode> tree;
    private final Button expandBtn = new Button("Expand All");
    private final Button collapseBtn = new Button("Collapse All");
    private final Button deleteBtn = new Button("Delete");

    public HistoryContainer(History history) {
        this.history = history;
        init();
    }
    
    public History getHistory() {
        return history;
    }

    private void init() {
        // TODO: Apply CSS
        TreeTableColumn<TreeNode, String> titleCol = new TreeTableColumn<>("Title");
        titleCol.setPrefWidth(200);
        titleCol.setCellValueFactory(param -> 
            new ReadOnlyObjectWrapper<>(param.getValue().getValue().getDisplayText())
        );

        TreeTableColumn<TreeNode, Integer> pointsCol = new TreeTableColumn<>("Points");
        pointsCol.setPrefWidth(100);
        pointsCol.setCellValueFactory(param -> 
            new ReadOnlyObjectWrapper<>(param.getValue().getValue().getPoints())
        );

        TreeItem<TreeNode> rootItem = buildTreeItem(history.getRoot());

        tree = new TreeTableView<>(rootItem);
        tree.getColumns().addAll(titleCol, pointsCol);
        tree.setShowRoot(false);
        tree.setColumnResizePolicy(TreeTableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        setTreeExpanded(tree.getRoot(), true);

        getChildren().addAll(getHeader(), tree);
    }

    private VBox getHeader() {
        // TODO: Apply CSS
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy (hh:mm a)");
        Label timestamp = new Label(history.getCreatedAt().format(formatter));

        HBox buttons = new HBox(expandBtn, collapseBtn, deleteBtn);
        attachEvents();

        HBox headerTop = new HBox(timestamp, Spacer.get(), buttons);

        VBox startingPoints = formattedBox(
            "Starting Points", 
            String.format("%,d pts", history.getStartingPoints())
        );
        VBox targetPoints = formattedBox(
            "Target Points",
            String.format("%,d pts", history.getTargetPoints())
        );
        VBox totalGained = formattedBox(
            "Total Points Gained",
            String.format("+%,d pts", history.getTotalPointsGained())
        );

        LocalDate date = history.getTargetReachedDate();
        VBox targetReachedDate = formattedBox(
            "Earliest Date to Reach Target",
            String.format(Locale.ENGLISH, "%tb %td, %tY", date, date, date)
        );

        HBox headerBottom = new HBox(startingPoints, targetPoints, totalGained, targetReachedDate);

        VBox header = new VBox(headerTop, new Separator(), headerBottom);
        return header;
    }

    private void attachEvents() {
        expandBtn.setOnAction(e -> {
            setTreeExpanded(tree.getRoot(), true);
        });

        collapseBtn.setOnAction(e -> {
            collapseTree();
        });

        UiUtils.setDebouncedAction(deleteBtn, e -> fireEvent(new CustomActionEvent(CustomActionEvent.DELETE, history)));
    }

    private void collapseTree() {
        TreeItem<?> root = tree.getRoot();

        if (root != null) {
            root.setExpanded(true);

            for (TreeItem<?> child : root.getChildren()) {
                setTreeExpanded(child, false);
            }
        }
    }

    private void setTreeExpanded(TreeItem<?> item, boolean expanded) {
        if (item != null && !item.isLeaf()) {
            item.setExpanded(expanded);

            for (TreeItem<?> child : item.getChildren()) {
                setTreeExpanded(child, expanded);
            }
        }
    }
    
    private VBox formattedBox(String title, String info) {
        // TODO: Apply CSS
        Label titleLabel = new Label(title);
        Label infoLabel = new Label(info);
        VBox box = new VBox(titleLabel, infoLabel);

        return box;
    }

    private TreeItem<TreeNode> buildTreeItem(TreeNode node) {
        TreeItem<TreeNode> item = new TreeItem<>(node);

        if (node.getChildren() != null && !node.getChildren().isEmpty()) {
            for (TreeNode child : node.getChildren()) {
                item.getChildren().add(buildTreeItem(child));
            }
        }

        return item;
    }
}
