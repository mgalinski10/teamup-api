package com.teamup.backend.infrastructure.persistence.seeder;

import java.time.OffsetDateTime;
import java.time.ZoneOffset;
import java.util.Set;
import java.util.UUID;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import com.teamup.backend.application.auth.PasswordEncoder;
import com.teamup.backend.domain.model.address.Address;
import com.teamup.backend.domain.model.address.PostCode;
import com.teamup.backend.domain.model.common.FirstName;
import com.teamup.backend.domain.model.common.LastName;
import com.teamup.backend.domain.model.event.*;
import com.teamup.backend.domain.model.facility.Coordinates;
import com.teamup.backend.domain.model.facility.Facility;
import com.teamup.backend.domain.model.facility.FacilityId;
import com.teamup.backend.domain.model.sport.Sport;
import com.teamup.backend.domain.model.user.*;
import com.teamup.backend.domain.repository.EventRepository;
import com.teamup.backend.domain.repository.FacilityRepository;
import com.teamup.backend.domain.repository.UserRepository;

@Component
public class DataSeeder implements ApplicationRunner {

    private final FacilityRepository facilityRepository;
    private final UserRepository userRepository;
    private final EventRepository eventRepository;
    private final PasswordEncoder passwordEncoder;

    // Facilities
    private final FacilityId facilityOrlkZaspa = new FacilityId(UUID.randomUUID());
    private final FacilityId facilityHalaOliwia = new FacilityId(UUID.randomUUID());
    private final FacilityId facilityTenisSopot = new FacilityId(UUID.randomUUID());
    private final FacilityId facilityBoiskoBrzez = new FacilityId(UUID.randomUUID());
    private final FacilityId facilityParkRun = new FacilityId(UUID.randomUUID());

    // Users
    private final UserId janId = new UserId(UUID.randomUUID());
    private final UserId adamId = new UserId(UUID.randomUUID());
    private final UserId kasiaId = new UserId(UUID.randomUUID());
    private final UserId piotrId = new UserId(UUID.randomUUID());
    private final UserId magdaId = new UserId(UUID.randomUUID());
    private final UserId tomekId = new UserId(UUID.randomUUID());
    private final UserId aniaId = new UserId(UUID.randomUUID());
    private final UserId marcinId = new UserId(UUID.randomUUID());

    public DataSeeder(
            FacilityRepository facilityRepository,
            UserRepository userRepository,
            PasswordEncoder passwordEncoder,
            EventRepository eventRepository) {
        this.facilityRepository = facilityRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.eventRepository = eventRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        seedFacilities();
        seedUsers();
        seedEvents();
    }

    // -----------------------------------------------------------------------
    // Facilities
    // -----------------------------------------------------------------------

    private void seedFacilities() {
        facilityRepository.save(new Facility(
                facilityOrlkZaspa,
                "Boisko Orlik Zaspa",
                new Address("Gospody", 1, new PostCode("80-337"), "Gdańsk"),
                new Coordinates(54.3839, 18.6017),
                Set.of(Sport.FOOTBALL)));

        facilityRepository.save(new Facility(
                facilityHalaOliwia,
                "Hala Sportowa Oliwia",
                new Address("Pokoleń Lechii Gdańsk", 1, new PostCode("80-560"), "Gdańsk"),
                new Coordinates(54.4041, 18.5683),
                Set.of(Sport.BASKETBALL)));

        facilityRepository.save(new Facility(
                facilityTenisSopot,
                "Korty Tenisowe Sopot",
                new Address("Armii Krajowej", 22, new PostCode("81-849"), "Sopot"),
                new Coordinates(54.4415, 18.5601),
                Set.of(Sport.TENIS)));

        facilityRepository.save(new Facility(
                facilityBoiskoBrzez,
                "Boisko Orlik Brzezno",
                new Address("Słowackiego", 114, new PostCode("80-173"), "Gdańsk"),
                new Coordinates(54.3962, 18.6437),
                Set.of(Sport.FOOTBALL, Sport.BASKETBALL)));

        facilityRepository.save(new Facility(
                facilityParkRun,
                "Park Reagana – trasa biegowa",
                new Address("Meissnera", 1, new PostCode("80-462"), "Gdańsk"),
                new Coordinates(54.3701, 18.6189),
                Set.of(Sport.RUNNING)));
    }

    // -----------------------------------------------------------------------
    // Users
    // -----------------------------------------------------------------------

    private void seedUsers() {
        userRepository.save(new User(
                janId,
                new Email("jan@teamup.com"),
                passwordEncoder.encode("kowalski1"),
                new FirstName("Jan"),
                new LastName("Kowalski"),
                Gender.MALE,
                new Bio("Gram w piłkę od 10 lat, lubię amatorskie mecze."),
                new Address("Polna", 12, new PostCode("77-777"), "Gdańsk"),
                null,
                UserRole.USER));

        userRepository.save(new User(
                adamId,
                new Email("adam@teamup.com"),
                passwordEncoder.encode("nowak1"),
                new FirstName("Adam"),
                new LastName("Nowak"),
                Gender.MALE,
                new Bio("Koszykarz z pasją, trenuję 3x w tygodniu."),
                new Address("Kasztanowa", 69, new PostCode("77-777"), "Gdańsk"),
                null,
                UserRole.USER));

        userRepository.save(new User(
                kasiaId,
                new Email("kasia@teamup.com"),
                passwordEncoder.encode("kowalczyk1"),
                new FirstName("Katarzyna"),
                new LastName("Kowalczyk"),
                Gender.FEMALE,
                new Bio("Tenisistka, szukam partnerów do gry na kortach."),
                new Address("Wrzeszczańska", 5, new PostCode("80-210"), "Gdańsk"),
                null,
                UserRole.USER));

        userRepository.save(new User(
                piotrId,
                new Email("piotr@teamup.com"),
                passwordEncoder.encode("wisniewski1"),
                new FirstName("Piotr"),
                new LastName("Wiśniewski"),
                Gender.MALE,
                new Bio("Biegam od 3 lat, interesuję się triathlonem."),
                new Address("Morska", 33, new PostCode("81-323"), "Gdynia"),
                null,
                UserRole.USER));

        userRepository.save(new User(
                magdaId,
                new Email("magda@teamup.com"),
                passwordEncoder.encode("wojcik1"),
                new FirstName("Magdalena"),
                new LastName("Wójcik"),
                Gender.FEMALE,
                new Bio("Lubię aktywny tryb życia, gram w tenisa i biegam."),
                new Address("Chopina", 8, new PostCode("81-708"), "Sopot"),
                null,
                UserRole.USER));

        userRepository.save(new User(
                tomekId,
                new Email("tomek@teamup.com"),
                passwordEncoder.encode("zielinski1"),
                new FirstName("Tomasz"),
                new LastName("Zieliński"),
                Gender.MALE,
                new Bio("Amator koszykówki, gram od liceum."),
                new Address("Długa", 17, new PostCode("80-827"), "Gdańsk"),
                null,
                UserRole.USER));

        userRepository.save(new User(
                aniaId,
                new Email("ania@teamup.com"),
                passwordEncoder.encode("lewandowska1"),
                new FirstName("Anna"),
                new LastName("Lewandowska"),
                Gender.FEMALE,
                new Bio("Biegaczka rekreacyjna, szukam grupy do wspólnych treningów."),
                new Address("Oliwska", 2, new PostCode("80-563"), "Gdańsk"),
                null,
                UserRole.USER));

        userRepository.save(new User(
                marcinId,
                new Email("marcin@teamup.com"),
                passwordEncoder.encode("kaminski1"),
                new FirstName("Marcin"),
                new LastName("Kamiński"),
                Gender.MALE,
                new Bio("Gram rekreacyjnie w kosza i piłkę nożną."),
                new Address("Batorego", 9, new PostCode("81-366"), "Gdynia"),
                null,
                UserRole.USER));
    }

    // -----------------------------------------------------------------------
    // Events
    // -----------------------------------------------------------------------

    private void seedEvents() {
        // 1. Piłka nożna – Orlik Zaspa (organizator: Jan)
        eventRepository.save(new Event(
                new EventId(UUID.randomUUID()),
                new EventTitle("Meczyk 5v5"),
                new EventDescription("Amatorski poziom, każdy mile widziany"),
                Sport.FOOTBALL,
                new EventDataRange(
                        OffsetDateTime.of(2026, 6, 1, 20, 30, 0, 0, ZoneOffset.UTC),
                        OffsetDateTime.of(2026, 6, 1, 21, 30, 0, 0, ZoneOffset.UTC)),
                new PlayersLimit(10),
                facilityOrlkZaspa,
                new Participant(janId, new FirstName("Jan"), new LastName("Kowalski"), null)));

        // 2. Piłka nożna – Orlik Brzezno (organizator: Adam)
        eventRepository.save(new Event(
                new EventId(UUID.randomUUID()),
                new EventTitle("Turniej 7v7 – Brzezno"),
                new EventDescription("Szukamy drużyn na mini-turniej, wymagany strój sportowy"),
                Sport.FOOTBALL,
                new EventDataRange(
                        OffsetDateTime.of(2026, 6, 7, 10, 0, 0, 0, ZoneOffset.UTC),
                        OffsetDateTime.of(2026, 6, 7, 13, 0, 0, 0, ZoneOffset.UTC)),
                new PlayersLimit(14),
                facilityBoiskoBrzez,
                new Participant(adamId, new FirstName("Adam"), new LastName("Nowak"), null)));

        // 3. Koszykówka – Hala Oliwia (organizator: Marcin)
        eventRepository.save(new Event(
                new EventId(UUID.randomUUID()),
                new EventTitle("Koszykówka 3v3"),
                new EventDescription("Luźna gra streetball, poziom średniozaawansowany"),
                Sport.BASKETBALL,
                new EventDataRange(
                        OffsetDateTime.of(2026, 6, 10, 18, 0, 0, 0, ZoneOffset.UTC),
                        OffsetDateTime.of(2026, 6, 10, 19, 30, 0, 0, ZoneOffset.UTC)),
                new PlayersLimit(6),
                facilityHalaOliwia,
                new Participant(marcinId, new FirstName("Marcin"), new LastName("Kamiński"), null)));

        // 4. Koszykówka – Orlik Brzezno (organizator: Tomek)
        eventRepository.save(new Event(
                new EventId(UUID.randomUUID()),
                new EventTitle("Wieczorne granie w kosza"),
                new EventDescription("Nieformalna gra 5v5, przyjdź i zagraj"),
                Sport.BASKETBALL,
                new EventDataRange(
                        OffsetDateTime.of(2026, 6, 12, 19, 0, 0, 0, ZoneOffset.UTC),
                        OffsetDateTime.of(2026, 6, 12, 20, 30, 0, 0, ZoneOffset.UTC)),
                new PlayersLimit(10),
                facilityBoiskoBrzez,
                new Participant(tomekId, new FirstName("Tomasz"), new LastName("Zieliński"), null)));

        // 5. Tenis – Korty Sopot (organizator: Kasia)
        eventRepository.save(new Event(
                new EventId(UUID.randomUUID()),
                new EventTitle("Sparring tenisowy"),
                new EventDescription("Szukam partnera do sparringu, poziom średni"),
                Sport.TENIS,
                new EventDataRange(
                        OffsetDateTime.of(2026, 6, 14, 9, 0, 0, 0, ZoneOffset.UTC),
                        OffsetDateTime.of(2026, 6, 14, 10, 30, 0, 0, ZoneOffset.UTC)),
                new PlayersLimit(2),
                facilityTenisSopot,
                new Participant(kasiaId, new FirstName("Katarzyna"), new LastName("Kowalczyk"), null)));

        // 6. Tenis – Korty Sopot (organizator: Magda)
        eventRepository.save(new Event(
                new EventId(UUID.randomUUID()),
                new EventTitle("Debel tenisowy"),
                new EventDescription("Szukamy dwójki do gry deblowej, poziom rekreacyjny"),
                Sport.TENIS,
                new EventDataRange(
                        OffsetDateTime.of(2026, 6, 17, 11, 0, 0, 0, ZoneOffset.UTC),
                        OffsetDateTime.of(2026, 6, 17, 12, 30, 0, 0, ZoneOffset.UTC)),
                new PlayersLimit(4),
                facilityTenisSopot,
                new Participant(magdaId, new FirstName("Magdalena"), new LastName("Wójcik"), null)));

        // 7. Bieganie – Park Reagana (organizator: Ania)
        eventRepository.save(new Event(
                new EventId(UUID.randomUUID()),
                new EventTitle("Poranny bieg w Parku Reagana"),
                new EventDescription("Spokojne tempo 5:30/km, trasa 8 km, zapraszamy każdego"),
                Sport.RUNNING,
                new EventDataRange(
                        OffsetDateTime.of(2026, 6, 18, 7, 0, 0, 0, ZoneOffset.UTC),
                        OffsetDateTime.of(2026, 6, 18, 8, 0, 0, 0, ZoneOffset.UTC)),
                new PlayersLimit(20),
                facilityParkRun,
                new Participant(aniaId, new FirstName("Anna"), new LastName("Lewandowska"), null)));

        // 8. Bieganie – Park Reagana (organizator: Piotr)
        eventRepository.save(new Event(
                new EventId(UUID.randomUUID()),
                new EventTitle("Interwały – trening szybkościowy"),
                new EventDescription("Trening dla biegaczy ze średnim doświadczeniem, tempo 4:45/km"),
                Sport.RUNNING,
                new EventDataRange(
                        OffsetDateTime.of(2026, 6, 22, 18, 0, 0, 0, ZoneOffset.UTC),
                        OffsetDateTime.of(2026, 6, 22, 19, 0, 0, 0, ZoneOffset.UTC)),
                new PlayersLimit(10),
                facilityParkRun,
                new Participant(piotrId, new FirstName("Piotr"), new LastName("Wiśniewski"), null)));
    }
}
