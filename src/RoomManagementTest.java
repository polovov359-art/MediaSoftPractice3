public class RoomManagementTest {
    public static void main(String[] args) {
        HotelRoomService<EconomyRoom> economyService = new HotelRoomService<>();
        HotelRoomService<StandardRoom> standardService = new HotelRoomService<>();
        HotelRoomService<LuxRoom> luxService = new HotelRoomService<>();
        HotelRoomService<UltraLuxRoom> ultraLuxService = new HotelRoomService<>();

        EconomyRoom economyRoom = new EconomyRoom(101);
        StandardRoom standardRoom = new StandardRoom(201);
        LuxRoom luxRoom = new LuxRoom(301);
        UltraLuxRoom ultraLuxRoom = new UltraLuxRoom(401);

        System.out.println("=== Тестирование EconomyRoom ===");
        testRoomService(economyService, economyRoom);

        System.out.println("\n=== Тестирование StandardRoom ===");
        testRoomService(standardService, standardRoom);

        System.out.println("\n=== Тестирование LuxRoom ===");
        testRoomService(luxService, luxRoom);

        System.out.println("\n=== Тестирование UltraLuxRoom ===");
        testRoomService(ultraLuxService, ultraLuxRoom);

        System.out.println("\n=== Тестирование ошибки двойного бронирования ===");
        try {
            economyService.reserve(economyRoom);
            economyService.reserve(economyRoom);
        } catch (RoomAlreadyBookedException e) {
            System.out.println("Поймано исключение: " + e.getMessage());
        }
    }

    private static <T extends Room> void testRoomService(HotelRoomService<T> service, T room) {
        System.out.println("Создана комната: " + room);

        service.clean(room);
        service.reserve(room);
        System.out.println("Статус после бронирования: " + room.isBooked());

        service.free(room);
        System.out.println("Статус после освобождения: " + room.isBooked());
    }
}