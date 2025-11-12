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
     fin = new Scanner(file);  // Setting up a scanner to read the node coordinates from file input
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
        System.out.println(node); //confirming creation of node object
      }
    System.out.println(nodelist); // confirming successful creation of list of nodes
    System.out.println();
    // traversing nodes in 2024 f1 race order
    double distance = 0.0;
    for(int i = 0; i < nodelist.size()-2; i++)
      {
        distance += nodelist.get(i).Calcdistance(nodelist.get(i+1));
      }
    System.out.println("Total distance for f1 track: " + distance);
    // nearest neighbor algorithm
    /*double shortest = 99999999.99;
    ArrayList<Node> shortestPath = new ArrayList<Node>();
     for(int i = 0; i < nodelist.size(); i++)
      {
        ArrayList<Node> visited = new ArrayList<Node>();
        visited.add(nodelist.get(i));

        Node closest1 = nodelist.get(i).Findclosest(nodelist, nodelist.get(i), visited);
        Node closest2 = closest1.Findclosest(nodelist, closest1, visited);
        Node closest3 = closest2.Findclosest(nodelist, closest2, visited);
        Node closest4 = closest3.Findclosest(nodelist, closest3, visited);
        Node closest5 = closest4.Findclosest(nodelist, closest4, visited);
        Node closest6 = closest5.Findclosest(nodelist, closest5, visited);
        Node closest7 = closest6.Findclosest(nodelist, closest6, visited);
        Node closest8 = closest7.Findclosest(nodelist, closest7, visited);
        Node closest9 = closest8.Findclosest(nodelist, closest8, visited);
        Node closest10 = closest9.Findclosest(nodelist, closest9, visited);
        Node closest11 = closest10.Findclosest(nodelist, closest10, visited);
        Node closest12 = closest11.Findclosest(nodelist, closest11, visited);
        Node closest13 = closest12.Findclosest(nodelist, closest12, visited);
        Node closest14 = closest13.Findclosest(nodelist, closest13, visited);
        Node closest15 = closest14.Findclosest(nodelist, closest14, visited);
        Node closest16 = closest15.Findclosest(nodelist, closest15, visited);
        Node closest17 = closest16.Findclosest(nodelist, closest16, visited);
        Node closest18 = closest17.Findclosest(nodelist, closest17, visited);
        Node closest19 = closest18.Findclosest(nodelist, closest18, visited);
        Node closest20 = closest19.Findclosest(nodelist, closest19, visited);
        Node closest21 = closest20.Findclosest(nodelist, closest20, visited);
        Node closest22 = closest21.Findclosest(nodelist, closest21, visited);
        Node closest23 = closest22.Findclosest(nodelist, closest22, visited);
        
        
        
        
        double distance = nodelist.get(i).Calcdistance(closest1) + closest1.Calcdistance(closest2) + closest2.Calcdistance(closest3) + closest3.Calcdistance(closest4) + closest4.Calcdistance(closest5) + closest5.Calcdistance(closest6) + closest6.Calcdistance(closest7) + closest7.Calcdistance(closest8) + closest8.Calcdistance(closest9) + closest9.Calcdistance(closest10) + closest10.Calcdistance(closest11) + closest11.Calcdistance(closest12) + closest12.Calcdistance(closest13) + closest13.Calcdistance(closest14) + closest14.Calcdistance(closest15) + closest15.Calcdistance(closest16) + closest16.Calcdistance(closest17) + closest17.Calcdistance(closest18) + closest18.Calcdistance(closest19) + closest19.Calcdistance(closest20) + closest20.Calcdistance(closest21) + closest21.Calcdistance(closest22) + closest22.Calcdistance(closest23);
        
        System.out.println("Combination" + " " + i);
        System.out.println("Total Distance:" + distance);

        if (distance < shortest)
        {
          shortest = distance;
          shortestPath = visited;
        }
        
      }
    System.out.println("Shortest Path:");
    for(Node x: shortestPath)
      {
        System.out.println(x);
      }
    System.out.println("Shortest Distance:" + shortest);
      

    /*Brute force algorithm
    double shortest = 999999999999.9;
    for(int i = 0; i < nodelist.size(); i++)
      {
        for(int j = 0; j < nodelist.size(); j++)
          {
            for(int k = 0; k < nodelist.size(); k++)
              {
                for(int l = 0; l < nodelist.size(); l++)
                  {
                    for(int m = 0; m < nodelist.size(); m++)
                      {
                        if(i != j && i != k && i != l && i != m && j != k && j != l && j != m && k != l && k != m && l != m)
                        {
                          double temp = nodelist.get(i).Calcdistance(nodelist.get(j)) + nodelist.get(j).Calcdistance(nodelist.get(k)) + nodelist.get(k).Calcdistance(nodelist.get(l)) + nodelist.get(l).Calcdistance(nodelist.get(m));
                          if(temp < shortest)
                          {
                            shortest = temp;
                          
                          System.out.println("new shortest: " + nodelist.get(i) + nodelist.get(j) + nodelist.get(k) + nodelist.get(l) + nodelist.get(m) + " = " + shortest);
                          }
                        }
                      }
                  }
              }
          }
      }
    System.out.println(shortest);
    */
  }
}



