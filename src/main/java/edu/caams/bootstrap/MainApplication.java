package edu.caams.bootstrap;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import edu.caams.presentation.masterdata.StudentPageController;
import java.nio.file.*;
public final class MainApplication extends Application {
    @Override public void start(Stage stage) throws Exception {
        Path data=Path.of(System.getProperty("user.home"),".caams-m0"); Files.createDirectories(data);
        var context=new ApplicationContext(data.resolve("caams-demo.db"));
        var loader=new FXMLLoader(getClass().getResource("/edu/caams/ui/student-page.fxml"));
        var root=loader.load(); StudentPageController controller=loader.getController(); controller.setService(context.students());
        Scene scene=new Scene(root,1440,900);scene.getStylesheets().add(getClass().getResource("/edu/caams/ui/caams.css").toExternalForm());
        stage.setTitle("学院教务管理系统 · M0 开发样板（模拟教务员）");stage.setMinWidth(1280);stage.setMinHeight(720);stage.setScene(scene);stage.show();
    }
    public static void main(String[] args){launch(args);}
}
