public class LockerRoom {
    private Locker[] lockers;
    private int count;

    public LockerRoom(int capacity) {
        if (capacity < 1) {
            throw new IllegalArgumentException("Error: capacity must be positive");
        }
        this.lockers = new Locker[capacity];
        this.count = 0;
    }

    public void addLocker(int size) {
        if (count >= lockers.length) {
            throw new IllegalArgumentException("Error: locker room is full");
        }
        Locker locker = new Locker(count + 1, size);
        lockers[count] = locker;
        count++;
    }

    public Locker put(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Error: student cannot be null");
        }
        if (findLockerIndex(student.getName()) != -1) {
            throw new IllegalArgumentException("Error: " + student.getName() + " already has a locker");
        }

        Locker best = null;
        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (current.isFree() && current.getSize() >= student.getBagSize()) {
                if (best == null || current.getSize() < best.getSize()) {
                    best = current;
                }
            }
        }

        if (best == null) {
            throw new IllegalArgumentException("Error: no free locker for " + student.getName());
        }

        best.put(student);
        return best;
    }

    public Locker where(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Error: student name cannot be empty");
        }
        int index = findLockerIndex(name);
        if (index == -1) {
            throw new IllegalArgumentException("Error: " + name + " has no locker");
        }
        return lockers[index];
    }

    public Locker take(String name) {
        Locker locker = where(name);
        locker.take();
        return locker;
    }

    public String getStatus() {
        String result = "";
        for (int i = 0; i < count; i++) {
            result += lockers[i].toString() + "\n";
        }
        return result;
    }

    public String getReport() {
        String result = "";
        int occupiedCount = 0;
        int freeVolume = 0;
        int occupiedVolume = 0;
        int bagsVolume = 0;
        int emptyVolume = 0;

        for (int i = 0; i < count; i++) {
            Locker current = lockers[i];
            if (current.isFree()) {
                result += current.toString() + "\n";
                freeVolume += current.getSize();
            } else {
                int bag = current.getOwner().getBagSize();
                int empty = current.getEmptySpace();
                result += current.toString() + ", empty " + empty + " l\n";
                occupiedCount++;
                occupiedVolume += current.getSize();
                bagsVolume += bag;
                emptyVolume += empty;
            }
        }

        result += "Occupied lockers: " + occupiedCount + " of " + count + "\n";
        result += "Free volume: " + freeVolume + " l\n";
        result += "Occupied volume: " + occupiedVolume + " l (bags " + bagsVolume + " l, empty " + emptyVolume + " l)\n";
        return result;
    }

    private int findLockerIndex(String name) {
        for (int i = 0; i < count; i++) {
            if (!lockers[i].isFree() && lockers[i].getOwner().getName().equals(name)) {
                return i;
            }
        }
        return -1;
    }
}