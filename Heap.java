import java.util.ArrayList;
class Heap<T extends Comparable<T>>{
    public ArrayList<T> list;
    
    public int parent(int index){
        return (index-1)/2;
    }
    
    public Heap(){
        list=new ArrayList<>();
    }
    public void insert(T value){
        list.add(value);
        upheap(list.size()-1);
    }
    public void upheap(int index){
        if(index==0){
            return;
        }
        int p=parent(index);
        if(list.get(index).compareTo(list.get(p))<0){
            swap(index,p);
            upheap(p);
        }
    }
    public void swap(int first,int second){
        T temp=list.get(first);
        list.set(first,list.get(second));
        list.set(second,temp);
    }
}
class Main{
    public static void main(String[] args){
        Heap<Integer> heap=new Heap<>();
        heap.insert(22);
        heap.insert(12);
        heap.insert(33);
        
        System.out.println(heap);
    }
}