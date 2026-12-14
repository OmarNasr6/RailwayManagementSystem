package com.ainshams.railway;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.lang.reflect.Method;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Arrays;

public class DataSeeder {

    public static void main(String[] args) {
        EntityManagerFactory emf = null;
        EntityManager em = null;

        try {
            emf = Persistence.createEntityManagerFactory("RailwayPU");
            em = emf.createEntityManager();

            em.getTransaction().begin();

            // 1. Station (2 rows)
            Object s1 = createEntity("com.ainshams.railway.Station",
                    new String[]{"setStationId", "setStation_ID", "setStationID", "setId"}, 1,
                    new String[]{"setName", "setStationName", "setStation_Name"}, "Ramses Station",
                    new String[]{"setCity"}, "Cairo");

            Object s2 = createEntity("com.ainshams.railway.Station",
                    new String[]{"setStationId", "setStation_ID", "setStationID", "setId"}, 2,
                    new String[]{"setName", "setStationName", "setStation_Name"}, "Sidi Gaber Station",
                    new String[]{"setCity"}, "Alexandria");

            s1 = em.merge(s1);
            s2 = em.merge(s2);

            // 2. Train (2 rows)
            Object t1 = createEntity("com.ainshams.railway.Train",
                    new String[]{"setTrainId", "setTrain_ID", "setTrainID", "setId"}, 1,
                    new String[]{"setTrainNumber", "setTrain_Number", "setTrainNo"}, "901",
                    new String[]{"setType", "setTrainType", "setTrain_Type"}, "VIP",
                    new String[]{"setCapacity", "setTotalSeats", "setTotal_Seats"}, 200);

            Object t2 = createEntity("com.ainshams.railway.Train",
                    new String[]{"setTrainId", "setTrain_ID", "setTrainID", "setId"}, 2,
                    new String[]{"setTrainNumber", "setTrain_Number", "setTrainNo"}, "915",
                    new String[]{"setType", "setTrainType", "setTrain_Type"}, "Spanish",
                    new String[]{"setCapacity", "setTotalSeats", "setTotal_Seats"}, 180);

            t1 = em.merge(t1);
            t2 = em.merge(t2);

            // 3. Passenger (2 rows)
            Object p1 = createEntity("com.ainshams.railway.Passenger",
                    new String[]{"setPassengerId", "setPassenger_ID", "setPassengerID", "setId"}, 1,
                    new String[]{"setFirstName", "setFirst_Name"}, "Mirna",
                    new String[]{"setLastName", "setLast_Name"}, "Mahmoud",
                    new String[]{"setNationalId", "setNational_ID", "setNationalID"}, "30707270100011",
                    new String[]{"setEmail"}, "mirna@example.com");

            Object p2 = createEntity("com.ainshams.railway.Passenger",
                    new String[]{"setPassengerId", "setPassenger_ID", "setPassengerID", "setId"}, 2,
                    new String[]{"setFirstName", "setFirst_Name"}, "Seif",
                    new String[]{"setLastName", "setLast_Name"}, "Nasser",
                    new String[]{"setNationalId", "setNational_ID", "setNationalID"}, "30501010100022",
                    new String[]{"setEmail"}, "seif@example.com");

            p1 = em.merge(p1);
            p2 = em.merge(p2);

            // 4. PassengerPhone (2 rows)
            Object ph1 = createEntity("com.ainshams.railway.PassengerPhone",
                    new String[]{"setPassenger", "setPassengerObj"}, p1,
                    new String[]{"setPassengerId", "setPassenger_ID", "setPassengerID"}, 1,
                    new String[]{"setPhone", "setPhoneNumber", "setPhone_Number"}, "01011112222");

            Object ph2 = createEntity("com.ainshams.railway.PassengerPhone",
                    new String[]{"setPassenger", "setPassengerObj"}, p2,
                    new String[]{"setPassengerId", "setPassenger_ID", "setPassengerID"}, 2,
                    new String[]{"setPhone","setPhoneNumber", "setPhone_Number"}, "01233334444");

            em.merge(ph1);
            em.merge(ph2);

            // 5. Trip (2 rows)
            LocalDateTime dep1 = LocalDateTime.now().plusHours(2);
            LocalDateTime arr1 = LocalDateTime.now().plusHours(5);

            LocalDateTime dep2 = LocalDateTime.now().plusHours(4);
            LocalDateTime arr2 = LocalDateTime.now().plusHours(7);

            Object trip1 = createEntity("com.ainshams.railway.Trip",
                    new String[]{"setTripId", "setTrip_ID", "setTripID", "setId"}, 1,
                    new String[]{"setTrain"}, t1,
                    new String[]{"setFromStation", "setFrom_Station", "setOriginStation", "setOrigin_Station", "setFromStationId", "setFrom_Station_ID"}, s1,
                    new String[]{"setToStation", "setTo_Station", "setDestinationStation", "setDestination_Station", "setToStationId", "setTo_Station_ID"}, s2,
                    new String[]{"setDepartureTime", "setDeparture_Time"}, dep1,
                    new String[]{"setArrivalTime", "setArrival_Time"}, arr1,
                    new String[]{"setPrice", "setTicketPrice", "setTicket_Price"}, new BigDecimal("250.00"));

            Object trip2 = createEntity("com.ainshams.railway.Trip",
                    new String[]{"setTripId", "setTrip_ID", "setTripID", "setId"}, 2,
                    new String[]{"setTrain"}, t2,
                    new String[]{"setFromStation", "setFrom_Station", "setOriginStation", "setOrigin_Station", "setFromStationId", "setFrom_Station_ID"}, s2,
                    new String[]{"setToStation", "setTo_Station", "setDestinationStation", "setDestination_Station", "setToStationId", "setTo_Station_ID"}, s1,
                    new String[]{"setDepartureTime", "setDeparture_Time"}, dep2,
                    new String[]{"setArrivalTime", "setArrival_Time"}, arr2,
                    new String[]{"setPrice", "setTicketPrice", "setTicket_Price"}, new BigDecimal("180.00"));

            trip1 = em.merge(trip1);
            trip2 = em.merge(trip2);

            // 6. Ticket (2 rows)
            Object tk1 = createEntity("com.ainshams.railway.Ticket",
                    new String[]{"setTicketId", "setTicket_ID", "setTicketID", "setId"}, 1,
                    new String[]{"setSeatNumber", "setSeat_Number"}, "A12",
                    new String[]{"setBookingDate", "setBooking_Date"}, LocalDateTime.now(),
                    new String[]{"setStatus"}, "Confirmed",
                    new String[]{"setPassenger"}, p1,
                    new String[]{"setTrip"}, trip1);

            Object tk2 = createEntity("com.ainshams.railway.Ticket",
                    new String[]{"setTicketId", "setTicket_ID", "setTicketID", "setId"}, 2,
                    new String[]{"setSeatNumber", "setSeat_Number"}, "B25",
                    new String[]{"setBookingDate", "setBooking_Date"}, LocalDateTime.now(),
                    new String[]{"setStatus"}, "Booked",
                    new String[]{"setPassenger"}, p2,
                    new String[]{"setTrip"}, trip2);

            em.merge(tk1);
            em.merge(tk2);

            em.getTransaction().commit();
            System.out.println("DATA SEEDED INTO ALL 6 TABLES SUCCESSFULLY!");

        } catch (Exception ex) {
            if (em != null && em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            System.err.println("Error while seeding data:");
            ex.printStackTrace();
        } finally {
            if (em != null && em.isOpen()) {
                em.close();
            }
            if (emf != null && emf.isOpen()) {
                emf.close();
            }
        }
    }

    private static Object createEntity(String className, Object... pairs) throws Exception {
        Class<?> clazz = Class.forName(className);
        Object instance = clazz.getDeclaredConstructor().newInstance();

        for (int i = 0; i < pairs.length; i += 2) {
            String[] possibleNames = (String[]) pairs[i];
            Object value =pairs[i + 1];
            if (value == null) continue;

            for (Method m : clazz.getMethods()) {
                if (m.getParameterCount() == 1 && Arrays.asList(possibleNames).contains(m.getName())) {
                    Object converted = convertValue(value, m.getParameterTypes()[0]);
                    if (converted != null) {
                        m.invoke(instance, converted);
                        break;
                    }
                }
            }
        }
        return instance;
    }

    private static Object convertValue(Object val, Class<?> targetType) {
        if (targetType.isInstance(val)) {
            return val;
        }
        if (val instanceof LocalDateTime) {
            LocalDateTime ldt = (LocalDateTime) val;
            if (targetType == LocalDateTime.class) return ldt;
            if (targetType == java.sql.Timestamp.class) return java.sql.Timestamp.valueOf(ldt);
            if (targetType == LocalDate.class) return ldt.toLocalDate();
            if (targetType == java.sql.Date.class) return java.sql.Date.valueOf(ldt.toLocalDate());
            if (targetType == java.util.Date.class) return java.sql.Timestamp.valueOf(ldt);
            if (targetType == String.class) return ldt.toString();
        }
        if (val instanceof Number) {
            Number num = (Number) val;
            if (targetType == String.class) return num.toString();
            if (targetType == int.class || targetType == Integer.class) return num.intValue();
            if (targetType == long.class || targetType == Long.class) return num.longValue();
            if (targetType == double.class || targetType == Double.class) return num.doubleValue();
            if (targetType == float.class || targetType == Float.class) return num.floatValue();
            if (targetType == BigDecimal.class) return BigDecimal.valueOf(num.doubleValue());
        }
        if (val instanceof LocalDate) {
            LocalDate ld = (LocalDate) val;
            if (targetType == LocalDateTime.class) return ld.atStartOfDay();
            if (targetType == java.sql.Timestamp.class) return java.sql.Timestamp.valueOf(ld.atStartOfDay());
            if (targetType == java.sql.Date.class) return java.sql.Date.valueOf(ld);
            if (targetType == java.util.Date.class) return java.sql.Date.valueOf(ld);
            if (targetType == String.class) return ld.toString();
        }
        if (val instanceof String) {
            String s = (String) val;
            if (targetType == String.class) return s;
            if (targetType == int.class || targetType == Integer.class) {
                try { return Integer.parseInt(s); } catch (NumberFormatException ignored) {}
            }
            if (targetType == LocalDate.class) return LocalDate.parse(s);
            if (targetType == LocalDateTime.class) return LocalDate.parse(s).atStartOfDay();
            if (targetType == java.sql.Timestamp.class) return java.sql.Timestamp.valueOf(LocalDate.parse(s).atStartOfDay());
            if (targetType == java.sql.Date.class) return java.sql.Date.valueOf(s);
        }
        return null;
    }
}