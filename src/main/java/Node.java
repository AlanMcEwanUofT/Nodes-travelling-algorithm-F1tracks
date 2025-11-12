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
        
        if(!nodelist.get(i).equals(node))
        {
          if(visited.size() == 0)
          {
            double temp = node.Calcdistance(nodelist.get(i));
            if(temp<shortest || shortest==0.0)
              {
                shortest = temp;
                closest = nodelist.get(i);
              }
          }
          else
          {
          for(int j = 0; j < visited.size(); j++)
            {
              if(!visited.contains(nodelist.get(i)))
              {
                double temp = node.Calcdistance(nodelist.get(i));
                if(temp<shortest || shortest==0)
                  {
                    shortest = temp;
                    closest = nodelist.get(i);
                  }
              }}}}}
            
    visited.add(closest);
    return closest;
  }

  public ArrayList<Node> findPath(ArrayList<Node> nodelist, Node node, ArrayList<Node> visited)
  {
    while(!node.equals(nodelist.get(nodelist.size()-2)))
      {
        Node next = node.Findclosest(nodelist, node, visited);
        findPath(nodelist, next, visited);
      }
    return visited;
  }

  public double connectTheDots(ArrayList<Node> visited)
  {
    double distance = 0.0;
    for(int i = 0; i < visited.size()-2; i++)
      {
        distance += visited.get(i).Calcdistance(visited.get(i+1));
      }
    return distance;
  }

  public String toString()
  {
    return "Node: " + this.name + " x: " + this.posx + " y: " + this.posy;
  }
}