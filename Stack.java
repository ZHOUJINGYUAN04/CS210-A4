public class Stack<T> implements StackADT<T> {

    private SLL<T> list;

    public Stack() {
        list = new SLL<>();
    }

    @Override
    public void push(T value) {
        list.addFirst(value);
    }

    @Override
    public T pop() {
        if (isEmpty()) {
            throw new IllegalArgumentException("Cannot pop from empty stack");
        }
        return list.removeFirst();
    }

    @Override
    public T peek() {
        if (isEmpty()) {
            throw new IllegalArgumentException("Cannot peek from empty stack");
        }
        return list.get(0);
    }

    @Override
    public boolean isEmpty() {
        return list.isEmpty();
    }

    @Override
    public int size() {
        return list.size();
    }
}