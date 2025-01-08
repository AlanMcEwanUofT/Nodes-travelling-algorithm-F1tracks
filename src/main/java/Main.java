// import static org.junit.jupiter.api.Assertions.assertEquals;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;

// import org.junit.jupiter.api.Test;

public class Main {
  public static void main(String[] args) {
    File file = new File("text.txt");
    Scanner fin = null;
    try
    {
     fin = new Scanner(file);
    }
    catch (FileNotFoundException e)
    {
      System.exit(0);
    }
    
    fin.nextLine();   
    ArrayList<Node> nodelist = new ArrayList<Node>();

// Catching all node inputs into a list 
    
    while(fin.hasNextLine())
      {
        
        String line = fin.nextLine();

        String name = line.substring(0, line.indexOf(" "));
        
        double xPosition = Double.parseDouble(line.substring(line.indexOf(" ") + 2, line.indexOf(",")));
        double yPosition = Double.parseDouble(line.substring(line.indexOf(",") + 1, line.indexOf(")")));
        Node node = new Node(name, xPosition, yPosition);
        nodelist.add(node);
        System.out.println(node);
      }
    System.out.println(nodelist);

    //Calculating the distance between all nodes visiting the closest new node every time

    //recursive add to a list of visited node and then return that at the end in the order maybe?
    ArrayList<Node> visited = new ArrayList<Node>();
    for(int i = 0; i < nodelist.size(); i++)
      {
        Node closest = nodelist.get(i).Findclosest(nodelist, nodelist.get(i), visited);
        System.out.println(closest);
        visited.add(closest);
      }
  }
}



