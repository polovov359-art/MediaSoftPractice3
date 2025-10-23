abstract class Room {
    protected int roomNumber;
    protected int maxPeople;
    protected int pricePerNight;
    protected boolean isBooked;

    public Room(int roomNumber, int maxPeople, int pricePerNight) {
        this.roomNumber = roomNumber;
        this.maxPeople = maxPeople;
        this.pricePerNight = pricePerNight;
        this.isBooked = false;
    }

    public Room(int roomNumber, int pricePerNight) {
        this(roomNumber, (int)(Math.random() * 4) + 1, pricePerNight); // Случайное количество человек от 1 до 4
    }

    public int getRoomNumber() { return roomNumber; }
    public int getMaxPeople() { return maxPeople; }
    public int getPricePerNight() { return pricePerNight; }
    public boolean isBooked() { return isBooked; }

    protected void setBooked(boolean booked) { this.isBooked = booked; }

    @Override
    public String toString() {
        return "Room{" +
                "roomNumber=" + roomNumber +
                ", maxPeople=" + maxPeople +
                ", pricePerNight=" + pricePerNight +
                ", isBooked=" + isBooked +
                '}';
    }
}

class EconomyRoom extends Room {
    public EconomyRoom(int roomNumber) {
        super(roomNumber, 1000); // Эконом комната со случайным количеством человек и ценой 1000
    }
}

abstract class ProRoom extends Room {
    public ProRoom(int roomNumber, int maxPeople, int pricePerNight) {
        super(roomNumber, maxPeople, pricePerNight);
    }
}

class StandardRoom extends ProRoom {
    public StandardRoom(int roomNumber) {
        super(roomNumber, (int)(Math.random() * 3) + 2, 2000); // Стандарт комната 2-4 человека, цена 2000
    }
}

class LuxRoom extends ProRoom {
    public LuxRoom(int roomNumber) {
        super(roomNumber, (int)(Math.random() * 2) + 1, 5000); // Люкс комната 1-2 человека, цена 5000
    }
}

class UltraLuxRoom extends ProRoom {
    public UltraLuxRoom(int roomNumber) {
        super(roomNumber, 2, 10000); // Ультра люкс комната 2 человека, цена 10000
    }
}

class RoomAlreadyBookedException extends RuntimeException {
    public RoomAlreadyBookedException(String message) {
        super(message);
    }

    public RoomAlreadyBookedException(int roomNumber) {
        super("Комната №" + roomNumber + " уже забронирована!");
    }
}

interface RoomService<T extends Room> {
    void clean(T room);
    void reserve(T room);
    void free(T room);
}

class HotelRoomService<T extends Room> implements RoomService<T> {

    @Override
    public void clean(T room) {
        System.out.println("Комната №" + room.getRoomNumber() + " очищена");
    }

    @Override
    public void reserve(T room) {
        if (room.isBooked()) {
            throw new RoomAlreadyBookedException(room.getRoomNumber());
        }
        room.setBooked(true);
        System.out.println("Комната №" + room.getRoomNumber() + " успешно забронирована");
    }

    @Override
    public void free(T room) {
        room.setBooked(false);
        System.out.println("Комната №" + room.getRoomNumber() + " освобождена");
    }
}