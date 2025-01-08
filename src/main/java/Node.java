import java.util.ArrayList;
public class Node {
  String name;
  double posx;
  double posy;

  public Node(String name, Double posx, Double posy) {
    this.name = name;
    this.posx = posx;
    this.posy = posy;
  }

  public double Calcdistance(Node other){
    return Math.sqrt(Math.pow(this.posx - other.posx, 2) + Math.pow(this.posy - other.posy, 2));
  }

  public Node Findclosest(ArrayList<Node> nodelist, Node node, ArrayList<Node> visited)
  {
    double shortest = 0.0;
    Node closest = null;
    for(int i = 0; i < nodelist.size(); i++)
      {
        
        if(!nodelist.get(i).name.equals(node.name))
        {
          if(visited.contains(null))
          {
            double temp = node.Calcdistance(nodelist.get(i));
            if(temp<shortest || shortest==0)
              {
                shortest = temp;
                closest = nodelist.get(i);
              }
          }
          else
          {
          for(int j = 0; j < visited.size(); j++)
            {
              if(!nodelist.get(i).name.equals(visited.get(j).name))
              {
                double temp = node.Calcdistance(nodelist.get(i));
                if(temp<shortest || shortest==0)
                  {
                    shortest = temp;
                    closest = nodelist.get(i);
                  }
              }
            }
          }
        }
      }
    return closest;
  }

  public String toString()
  {
    return "Node: " + this.name + " x: " + this.posx + " y: " + this.posy;
  }
}