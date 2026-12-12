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
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TreeItem;
import javafx.scene.control.TreeTableColumn;
import javafx.scene.control.TreeTableView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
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
        TreeTableColumn<TreeNode, String> titleCol = new TreeTableColumn<>("Title");
        titleCol.setPrefWidth(200);
        titleCol.setCellValueFactory(param -> 
            new ReadOnlyObjectWrapper<>(param.getValue().getValue().getDisplayText())
        );
        titleCol.getStyleClass().addAll("mono-md", "title-header", "title-col");

        TreeTableColumn<TreeNode, String> pointsCol = new TreeTableColumn<>("Points");
        pointsCol.setPrefWidth(100);
        pointsCol.setCellValueFactory(param ->  {
            var item = param.getValue().getValue();
            String formatted = "+" + item.getPoints() + " pts";
            return new ReadOnlyObjectWrapper<>(formatted);
        });
        pointsCol.getStyleClass().addAll("mono-md", "points-header", "points-col");

        TreeItem<TreeNode> rootItem = buildTreeItem(history.getRoot());

        tree = new TreeTableView<>(rootItem);
        tree.getColumns().addAll(titleCol, pointsCol);
        tree.setShowRoot(false);
        tree.setColumnResizePolicy(TreeTableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);

        setTreeExpanded(tree.getRoot(), true);
        getChildren().addAll(getHeader(), tree);

        // Layout
        setSpacing(20);
        setPadding(new Insets(20));
    }

    private VBox getHeader() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMM dd, yyyy (hh:mm a)");
        Label timestamp = new Label(history.getCreatedAt().format(formatter));
        timestamp.getStyleClass().add("headline-md");
        timestamp.setAlignment(Pos.CENTER);

        HBox buttons = new HBox(expandBtn, collapseBtn, deleteBtn);
        deleteBtn.getStyleClass().add("btn-destructive");
        buttons.setSpacing(10);
        buttons.setPadding(new Insets(0, 10, 5, 0));
        attachEvents();

        HBox headerTop = new HBox(timestamp, Spacer.get(), buttons);
        headerTop.setPadding(new Insets(10, 10, 5, 10));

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

        HBox.setHgrow(startingPoints, Priority.ALWAYS);
        HBox.setHgrow(targetPoints, Priority.ALWAYS);
        HBox.setHgrow(totalGained, Priority.ALWAYS);
        HBox.setHgrow(targetReachedDate, Priority.ALWAYS);

        HBox headerBottom = new HBox(startingPoints, targetPoints, totalGained, targetReachedDate);
        headerBottom.setPadding(new Insets(5, 10, 10, 10));

        VBox header = new VBox(headerTop, new Separator(), headerBottom);
        
        header.getStyleClass().add("streak-day-cell");
        return header;
    }

    private void attachEvents() {
        expandBtn.setOnAction(e -> {
            setTreeExpanded(tree.getRoot(), true);
        });

        collapseBtn.setOnAction(e -> {
            collapseTree();
        });

        UiUtils.setDebouncedAction(deleteBtn, e -> fireEvent(new CustomActionEvent(CustomActionEvent.DELETE, history, deleteBtn)));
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
        Label titleLabel = new Label(title);
        Label infoLabel = new Label(info);
        VBox box = new VBox(titleLabel, infoLabel);
        
        titleLabel.getStyleClass().add("label-sm");
        infoLabel.getStyleClass().addAll("mono-md", "mono-black");
        box.setSpacing(5);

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
