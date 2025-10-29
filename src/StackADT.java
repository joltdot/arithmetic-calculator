public interface StackADT<X> {
    public void push(X objeto);

    public X peek();

    public X pop();

    public boolean isEmpty();
}
