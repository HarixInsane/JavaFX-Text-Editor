import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.io.*;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import javafx.stage.FileChooser;

public class App extends Application {
    File sf=null;
public void start(Stage stage)
{
    VBox l=new VBox();
    MenuBar mb=new MenuBar();
    Menu m1=new Menu("File");
    MenuItem mi01=new MenuItem("New");
    MenuItem mi02=new MenuItem("Load");
    MenuItem mi03=new MenuItem("Save");
    MenuItem mi04=new MenuItem("Save as");
    MenuItem mi05=new MenuItem("Close");
    
    Menu m2=new Menu("Edit");
    MenuItem mi11=new MenuItem("Cut");
    MenuItem mi12=new MenuItem("Copy");
    MenuItem mi13=new MenuItem("Paste");
    m1.getItems().addAll(mi01,mi02,mi03,mi04,mi05);
    m2.getItems().addAll(mi11,mi12,mi13);
    mb.getMenus().addAll(m1,m2);
    
    TextArea tx=new TextArea();
    tx.setPrefSize(700, 900);
    
    mi01.setOnAction(e1 ->{
    Dialog<String> d=new Dialog<String>();
    d.setTitle("Warning!!!");
    d.getDialogPane().setContent(new Label("If you haven't saved current contents into a file, Save it before opening another file..."));
    ButtonType b1=new ButtonType("Proceed");
    ButtonType b2=new ButtonType("Back");
    d.getDialogPane().getButtonTypes().addAll(b1,b2);
    Optional<String> res =d.showAndWait();
    String check=String.valueOf(res);
    if(check.contains("Proceed"))
    {
        stage.setTitle("TextEditor");
        sf=null;
        tx.setText("");
    }
});
    mi02.setOnAction(e2-> {
    Dialog<String> d=new Dialog<String>();
    d.setTitle("Warning!!!");
    d.getDialogPane().setContent(new Label("If you haven't saved current contents into a file, Save it before creating new..."));
    ButtonType b1=new ButtonType("Proceed");
    ButtonType b2=new ButtonType("Back");
    d.getDialogPane().getButtonTypes().addAll(b1,b2);
    Optional<String> res =d.showAndWait();
    String check=String.valueOf(res);
    if(check.contains("Proceed")){
    FileChooser fc1=new FileChooser();
    fc1.setTitle("Choose");
    sf=fc1.showOpenDialog(stage);
    if (sf != null)
    {
        try{
            Path path1=Paths.get(sf.getAbsolutePath());
            stage.setTitle("TextEditor - "+ path1);
            String content=Files.readString(path1);
            tx.setText(content);
        }
        catch(IOException e)
        {
            System.out.println(e.getMessage());
        }
    }
    }
});
    mi03.setOnAction(e3->{
        if(sf==null)
        {
    FileChooser fc2=new FileChooser();
    fc2.setTitle("Save");
    sf=fc2.showSaveDialog(stage);
    try
    {
        sf.createNewFile();
    }
    catch(IOException e1)
    {
        System.out.println(e1.getMessage());
    }
        }
    Path path2=Paths.get(sf.getAbsolutePath());
    stage.setTitle("TextEditor - "+ path2);
    try {
        Files.write(path2, tx.getText().getBytes());
    } catch (IOException e2) {
        e2.getMessage();
    }
});
    mi04.setOnAction(e4 -> {
    FileChooser fc2=new FileChooser();
    fc2.setTitle("Save");
    sf=fc2.showSaveDialog(stage);
    try
    {
        sf.createNewFile();
        Path path3=Paths.get(sf.getAbsolutePath());
        stage.setTitle("TextEditor - "+ path3);
        Files.write(path3, tx.getText().getBytes());
    }
    catch(IOException ex)
    {
        System.out.println(ex.getMessage());
    }
    });
    mi05.setOnAction(e5->stage.close());
    mi11.setOnAction(e6-> tx.cut());
    mi12.setOnAction(e6-> tx.copy());
    mi13.setOnAction(e6-> tx.paste());
    
    l.getChildren().addAll(mb,tx);
    Scene s=new Scene(l,700,700);
    stage.setTitle("TextEditor");
    stage.setScene(s);
    stage.show();
}
public static void main(String args[])
{
	launch(args);
}
} 
