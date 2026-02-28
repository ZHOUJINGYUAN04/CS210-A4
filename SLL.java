import java.util.Iterator;
import java.util.NoSuchElementException;

public class SLL<T> implements ListADT<T>, NodeBasedOps<T>, Iterable<T> {

    public NodeSL<T> head;
    public NodeSL<T> tail;
    public int size;

    public SLL() {
        head = null;
        tail = null;
        size = 0;
    }

    public SLL(SLL<T> other) {
        if (other == null) throw new IllegalArgumentException("other cannot be null");

        head = null;
        tail = null;
        size = 0;

        if (other.head == null) return;

        head = new NodeSL<>(other.head.getData(), null);
        NodeSL<T> thisCur = head;

        NodeSL<T> otherCur = other.head.getNext();
        size = 1;

        while (otherCur != null) {
            NodeSL<T> newNode = new NodeSL<>(otherCur.getData(), null);
            thisCur.setNext(newNode);
            thisCur = newNode;
            size++;
            otherCur = otherCur.getNext();
        }

        tail = thisCur;
    }

    // index check
    private void checkElementIndex(int index) {
        if (index < 0 || index >= size) throw new IndexOutOfBoundsException();
    }

    private void checkPositionIndex(int index) {
        if (index < 0 || index > size) throw new IndexOutOfBoundsException();
    }

    private NodeSL<T> nodeAt(int index) {
        checkElementIndex(index);
        NodeSL<T> cur = head;
        for (int i = 0; i < index; i++) cur = cur.getNext();
        return cur;
    }

    // iterator
    @Override
    public Iterator<T> iterator() {
        return new SLLIterator();
    }

    private class SLLIterator implements Iterator<T> {
        private NodeSL<T> cur = head;

        @Override
        public boolean hasNext() {
            return cur != null;
        }

        @Override
        public T next() {
            if (!hasNext()) throw new NoSuchElementException();
            T data = cur.getData();
            cur = cur.getNext();
            return data;
        }
    }

    //List ADT
    @Override
    public int size() { return size; }

    @Override
    public boolean isEmpty() { return size == 0; }

    @Override
    public T get(int index) {
        return nodeAt(index).getData();
    }

    @Override
    public T set(int index, T element) {
        NodeSL<T> n = nodeAt(index);
        T old = n.getData();
        n.setData(element);
        return old;
    }

    @Override
    public void add(int index, T element) {
        checkPositionIndex(index);
        if (index == 0) {
            addFirst(element);
        } else if (index == size) {
            addLast(element);
        } else {
            NodeSL<T> prev = nodeAt(index - 1);
            prev.setNext(new NodeSL<>(element, prev.getNext()));
            size++;
        }
    }

    @Override
    public T remove(int index) {
        checkElementIndex(index);
        if (index == 0) return removeFirst();
        if (index == size - 1) return removeLast();
        NodeSL<T> prev = nodeAt(index - 1);
        NodeSL<T> target = prev.getNext();
        prev.setNext(target.getNext());
        size--;
        return target.getData();
    }

    // NodebasedOps
    @Override
    public NodeSL<T> getHead() { return head; }

    @Override
    public NodeSL<T> getTail() { return tail; }

    @Override
    public void addFirst(T v) {
        NodeSL<T> newNode = new NodeSL<>(v, head);
        head = newNode;
        if (size == 0) tail = newNode;
        size++;
    }

    @Override
    public void addLast(T v) {
        NodeSL<T> newNode = new NodeSL<>(v, null);
        if (size == 0) {
            head = newNode;
            tail = newNode;
            size = 1;
        } else {
            tail.setNext(newNode);
            tail = newNode;
            size++;
        }
    }

    @Override
    public void addAfter(NodeSL<T> here, T v) {
        if (here == null) {
            addFirst(v);
            return;
        }
        NodeSL<T> newNode = new NodeSL<>(v, here.getNext());
        here.setNext(newNode);
        if (here == tail) tail = newNode;
        size++;
    }

    @Override
    public T removeFirst() {
        if (head == null) throw new IllegalStateException("removeFirst from empty list");
        T out = head.getData();
        head = head.getNext();
        size--;
        if (size == 0) tail = null;
        return out;
    }

    @Override
    public T removeLast() {
        if (head == null) throw new IllegalStateException("removeLast from empty list");
        if (size == 1) return removeFirst();
        NodeSL<T> prev = nodeAt(size - 2);
        T out = tail.getData();
        prev.setNext(null);
        tail = prev;
        size--;
        return out;
    }

    @Override
    public T removeAfter(NodeSL<T> here) {
        if (head == null) throw new IllegalStateException("removeAfter from empty list");
        if (here == null) return removeFirst();
        NodeSL<T> target = here.getNext();
        if (target == null) throw new IllegalStateException("no element after given node");
        here.setNext(target.getNext());
        if (target == tail) tail = here;
        size--;
        return target.getData();
    }

    // A3 split method
    public SLL<T> splitCopy(int index) {
        checkPositionIndex(index);
        SLL<T> out = new SLL<>();
        if (index == size) return out;

        NodeSL<T> cur = (index == 0) ? head : nodeAt(index);
        out.head = new NodeSL<>(cur.getData(), null);
        out.size = 1;
        NodeSL<T> outTail = out.head;
        cur = cur.getNext();

        while (cur != null) {
            NodeSL<T> newNode = new NodeSL<>(cur.getData(), null);
            outTail.setNext(newNode);
            outTail = newNode;
            out.size++;
            cur = cur.getNext();
        }
        out.tail = outTail;
        return out;
    }

    public SLL<T> splitTransfer(int index) {
        checkPositionIndex(index);
        SLL<T> out = new SLL<>();
        if (index == 0) {
            out.head = head;
            out.tail = tail;
            out.size = size;
            head = null;
            tail = null;
            size = 0;
            return out;
        }
        if (index == size) return out;

        NodeSL<T> prev = nodeAt(index - 1);
        out.head = prev.getNext();
        out.tail = tail;
        out.size = size - index;
        prev.setNext(null);
        tail = prev;
        size = index;
        return out;
    }

}