package edu.caams.presentation.masterdata;
import edu.caams.application.masterdata.StudentService;
import edu.caams.domain.student.Student;
import edu.caams.domain.shared.BusinessException;
import javafx.fxml.FXML;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.geometry.Insets;
public final class StudentPageController {
    @FXML private TextField keyword;
    @FXML private TableView<Student> table;
    @FXML private TableColumn<Student,String> noCol,nameCol,majorCol,classCol;
    @FXML private Label feedback,count;
    private StudentService service;
    @FXML private void initialize(){noCol.setCellValueFactory(c->new ReadOnlyStringWrapper(c.getValue().studentNo()));nameCol.setCellValueFactory(c->new ReadOnlyStringWrapper(c.getValue().name()));majorCol.setCellValueFactory(c->new ReadOnlyStringWrapper(c.getValue().major()));classCol.setCellValueFactory(c->new ReadOnlyStringWrapper(c.getValue().className()));table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);table.setPlaceholder(new Label("暂无学生记录"));}
    public void setService(StudentService s){service=s;refresh();}
    @FXML private void refresh(){if(service==null)return;run(()->{var items=service.search(keyword.getText());table.setItems(FXCollections.observableArrayList(items));count.setText("共 "+items.size()+" 条记录");});}
    @FXML private void reset(){keyword.clear();refresh();}
    @FXML private void add(){editDialog(null);}
    @FXML private void edit(){var selected=table.getSelectionModel().getSelectedItem();if(selected==null){feedback.setText("请先选择一条学生记录");return;}editDialog(selected);}
    @FXML private void delete(){var selected=table.getSelectionModel().getSelectedItem();if(selected==null){feedback.setText("请先选择一条学生记录");return;}var alert=new Alert(Alert.AlertType.CONFIRMATION,"确认删除所选学生？",ButtonType.OK,ButtonType.CANCEL);if(alert.showAndWait().orElse(ButtonType.CANCEL)==ButtonType.OK)run(()->{service.deleteStudent(selected.id());refresh();});}
    private void editDialog(Student selected){
        Dialog<ButtonType> d=new Dialog<>();d.setTitle(selected==null?"新增学生":"修改学生");d.getDialogPane().getButtonTypes().addAll(ButtonType.OK,ButtonType.CANCEL);
        TextField no=new TextField(selected==null?"":selected.studentNo()),name=new TextField(selected==null?"":selected.name()),major=new TextField(selected==null?"":selected.major()),group=new TextField(selected==null?"":selected.className());no.setEditable(selected==null);
        GridPane grid=new GridPane();grid.setHgap(12);grid.setVgap(12);grid.setPadding(new Insets(20));grid.addRow(0,new Label("学号"),no);grid.addRow(1,new Label("姓名"),name);grid.addRow(2,new Label("专业"),major);grid.addRow(3,new Label("班级"),group);Label error=new Label();error.setStyle("-fx-text-fill:#B42318");grid.add(error,0,4,2,1);d.getDialogPane().setContent(grid);
        d.getDialogPane().lookupButton(ButtonType.OK).addEventFilter(javafx.event.ActionEvent.ACTION,e->{try{if(selected==null)service.addStudent(no.getText(),name.getText(),major.getText(),group.getText());else service.updateStudent(selected.id(),name.getText(),major.getText(),group.getText());}catch(BusinessException ex){error.setText(ex.getMessage());e.consume();}});
        if(d.showAndWait().orElse(ButtonType.CANCEL)==ButtonType.OK)refresh();
    }
    private void run(Runnable action){try{feedback.setText("");action.run();}catch(BusinessException e){feedback.setText(e.getMessage());}}
}
