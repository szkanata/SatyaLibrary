package Graph;

public class Node {
    private int data;
    private Edge headEdge;

    public Node(int data) {
        this.data = data;
        this.headEdge = null;
    }

    public int getData() {
        return data;
    }

    public void setData(int data) {
        this.data = data;
    }

    public Edge getHeadEdge() {
        return headEdge;
    }

    public void addEdge(Node to, int weight) {
        Edge existing = findEdge(to);
        if (existing != null) {
            existing.setWeight(weight);
            return;
        }

        Edge newEdge = new Edge(this, to, weight);
        if (headEdge == null) {
            headEdge = newEdge;
        } else {
            Edge current = headEdge;
            while (current.getNext() != null) {
                current = current.getNext();
            }
            current.setNext(newEdge);
        }
    }

    public Edge findEdge(Node to) {
        Edge current = headEdge;
        while (current != null) {
            if (current.getTo() == to) {
                return current;
            }
            current = current.getNext();
        }
        return null;
    }

    public boolean removeEdgeTo(Node target) {
        if (headEdge == null) {
            return false;
        }

        if (headEdge.getTo() == target) {
            headEdge = headEdge.getNext();
            return true;
        }

        Edge current = headEdge;
        while (current.getNext() != null) {
            if (current.getNext().getTo() == target) {
                current.setNext(current.getNext().getNext());
                return true;
            }
            current = current.getNext();
        }
        return false;
    }
}
