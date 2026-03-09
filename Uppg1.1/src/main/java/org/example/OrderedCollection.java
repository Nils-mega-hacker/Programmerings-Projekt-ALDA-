package org.example;

/**
 * OrderedCollection är en enkel samlingsklass för Comparable-element.
 * <p>
 * Samlingen håller alltid elementen i sorterad ordning.
 * Elementen kan läggas till, tas bort eller kontrolleras för min/max.
 * Det finns ingen metod för att hämta element via index utifrån.
 * </p>
 *
 * @param <T> typen av element som lagras i samlingen; måste implementera Comparable
 */
public class OrderedCollection<T extends Comparable<T>> {

    /** Intern array som förvarar elementen i sorterad ordning */
    private T[] data;

    /** Antalet element som finns i samlingen */
    private int size;

    /**
     * Skapar en tom OrderedCollection med initial kapacitet på 10.
     */
    public OrderedCollection() {
        size = 0;
        data = (T[]) new Comparable[10];
    }

    /**
     * Lägger till ett element i samlingen på korrekt plats så att
     * sorteringsordningen bibehålls.
     *
     * @param value elementet som ska läggas till
     */
    public void insert(T value) {
        int currentIndex = 0;

        while (currentIndex < size && data[currentIndex].compareTo(value) <= 0) {
            currentIndex++;
        }

        for (int i = size; i > currentIndex; i--) {
            data[i] = data[i - 1];
        }

        data[currentIndex] = value;
        size++;
    }

    /**
     * Tar bort ett element från samlingen.
     * <p>
     * Söker efter det första elementet som är lika med value och tar bort det.
     * Efter borttagning flyttas efterföljande element ett steg åt vänster.
     * </p>
     *
     * @param value elementet som ska tas bort
     * @throws IllegalArgumentException om elementet inte finns i samlingen
     */
    public void delete(T value) {
        for (int i = 0; i < size; i++) {
            if(data[i].compareTo(value) == 0) {
                for(int j = i; j < size-1; j++) {
                    data[j] = data[j + 1];
                }

                data[size - 1] = null;
                size--;
                return;
            }
        }
        throw new IllegalArgumentException("Värdet finns inte i samlingen");
    }

    /**
     * Returnerar det minsta elementet i samlingen.
     *
     * @return det minsta elementet
     * @throws IllegalStateException om samlingen är tom
     */
    public T findMin() {
        if (isEmpty()) throw new IllegalStateException("Samlingen är tom");
        return data[0];
    }

    /**
     * Returnerar det största elementet i samlingen.
     *
     * @return det största elementet
     * @throws IllegalStateException om samlingen är tom
     */
    public T findMax() {
        if (isEmpty()) throw new IllegalStateException("Samlingen är tom");
        return data[size-1];
    }

    /**
     * Kontrollerar om samlingen är tom.
     *
     * @return true om samlingen är tom, annars false
     */
    public boolean isEmpty(){
        return size == 0;
    }

    /**
     * Tar bort alla element från samlingen.
     * <p>
     * Efter anrop kommer samlingen vara tom.
     * </p>
     */
    public void makeEmpty(){
        for (int i = 0; i < size; i++){
            data[i] = null;
        }
        size = 0;
    }
}