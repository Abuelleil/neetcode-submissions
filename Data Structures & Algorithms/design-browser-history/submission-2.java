class History{
    String url;
    History next;
    History prev;
    public History(String url){
        this.url = url;
    }
}
class BrowserHistory {
    History current;
    int length;

    public BrowserHistory(String homepage) {
        this.current=new History(homepage);
        // this.length=1;
    }
    
    public void visit(String url) {
        History newNode = new History(url);
        this.current.next = newNode;
        newNode.prev = this.current;
        newNode.next = null;
        this.current = newNode;
        length++;
    }
    
    public String back(int steps) {
        while (steps > 0 && current.prev != null) {
            current = current.prev;
            steps--;
        }
    return current.url;
    }
    
    public String forward(int steps) {
        while (steps > 0 && current.next != null) {
        current = current.next;
        steps--;
    }
    return current.url;
    }
}

/**
 * Your BrowserHistory object will be instantiated and called as such:
 * BrowserHistory obj = new BrowserHistory(homepage);
 * obj.visit(url);
 * String param_2 = obj.back(steps);
 * String param_3 = obj.forward(steps);
 */