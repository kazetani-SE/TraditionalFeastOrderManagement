package module;

public interface Workable<T>{
    public boolean isSaved();
    public void addNew(T x);
    public boolean update(T x);
    public T searchById(String id);
    public void readFromFile();
    public void saveToFile();
}
