package com.example.cinema.config;

import com.example.cinema.domain.*;
import com.example.cinema.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.math.BigDecimal;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

@Configuration
@RequiredArgsConstructor
public class DataInitializer {
    private final AppUserRepository appUserRepository;
    private final MovieRepository movieRepository;
    private final ScreeningRepository screeningRepository;
    private final SeatRepository seatRepository;
    private final PasswordEncoder passwordEncoder;

    @Bean
    CommandLineRunner seed() {
        return args -> {
            if (appUserRepository.count() == 0) {
                appUserRepository.saveAll(List.of(
                        buildUser("admin@example.com", "管理者", "adminpass", Role.ADMIN),
                        buildUser("staff@example.com", "スタッフ", "staffpass", Role.STAFF),
                        buildUser("customer@example.com", "顧客", "password", Role.CUSTOMER)
                ));
            }

            if (movieRepository.count() == 0) {
                Movie neonCarbon = new Movie();
                neonCarbon.setTitle("ネオン・カーボン");
                neonCarbon.setImageUrl("/images/neon.png");
                neonCarbon.setDescription("未来都市を舞台にしたサイバースリラー。");
                neonCarbon.setDurationMinutes(128);
                neonCarbon.setRating("PG12");
                neonCarbon.setTrailerUrl("https://example.com/trailer/neon");
                neonCarbon.setTags(Set.of("SF", "アクション"));
                neonCarbon.setStatus(MovieStatus.NOW_SHOWING);
                movieRepository.save(neonCarbon);

                Movie emeraldOdyssey = new Movie();
                emeraldOdyssey.setTitle("エメラルド・オデッセイ");
                emeraldOdyssey.setImageUrl("/images/emerald.png");
                emeraldOdyssey.setDescription("深海探索ドキュメンタリー。");
                emeraldOdyssey.setDurationMinutes(102);
                emeraldOdyssey.setRating("G");
                emeraldOdyssey.setTrailerUrl("https://example.com/trailer/emerald");
                emeraldOdyssey.setTags(Set.of("ドキュメンタリー"));
                emeraldOdyssey.setStatus(MovieStatus.COMING_SOON);
                movieRepository.save(emeraldOdyssey);

                Movie midnightExpress = new Movie();
                midnightExpress.setTitle("ミッドナイト・エクスプレス");
                midnightExpress.setImageUrl("/images/midnight.png");
                midnightExpress.setDescription("真夜中の高速バスで起きる密室サスペンス。");
                midnightExpress.setDurationMinutes(110);
                midnightExpress.setRating("R15");
                midnightExpress.setTrailerUrl("https://example.com/trailer/midnight");
                midnightExpress.setTags(Set.of("サスペンス", "スリラー"));
                midnightExpress.setStatus(MovieStatus.NOW_SHOWING);
                movieRepository.save(midnightExpress);

                Movie auroraWaltz = new Movie();
                auroraWaltz.setTitle("オーロラ・ワルツ");
                auroraWaltz.setImageUrl("/images/aurora.png");
                auroraWaltz.setDescription("北欧の街を舞台にしたヒューマンドラマ。");
                auroraWaltz.setDurationMinutes(118);
                auroraWaltz.setRating("PG12");
                auroraWaltz.setTrailerUrl("https://example.com/trailer/aurora");
                auroraWaltz.setTags(Set.of("ドラマ"));
                auroraWaltz.setStatus(MovieStatus.NOW_SHOWING);
                movieRepository.save(auroraWaltz);

                Movie stardustKids = new Movie();
                stardustKids.setTitle("スターダスト・キッズ");
                stardustKids.setImageUrl("/images/stardust.png");
                stardustKids.setDescription("宇宙を夢見る兄妹の冒険ファンタジー。");
                stardustKids.setDurationMinutes(95);
                stardustKids.setRating("G");
                stardustKids.setTrailerUrl("https://example.com/trailer/stardust");
                stardustKids.setTags(Set.of("ファンタジー", "ファミリー"));
                stardustKids.setStatus(MovieStatus.COMING_SOON);
                movieRepository.save(stardustKids);

                Movie cyberGarden = new Movie();
                cyberGarden.setTitle("サイバー・ガーデン");
                cyberGarden.setImageUrl("/images/cybergarden.png");
                cyberGarden.setDescription("仮想庭園で起きるA I と人間の攻防。");
                cyberGarden.setDurationMinutes(105);
                cyberGarden.setRating("PG12");
                cyberGarden.setTrailerUrl("https://example.com/trailer/cybergarden");
                cyberGarden.setTags(Set.of("SF", "ドラマ"));
                cyberGarden.setStatus(MovieStatus.NOW_SHOWING);
                movieRepository.save(cyberGarden);

                Movie crimsonLagoon = new Movie();
                crimsonLagoon.setTitle("クリムゾン・ラグーン");
                crimsonLagoon.setImageUrl("/images/crimson.png");
                crimsonLagoon.setDescription("孤島の研究施設で起こるミステリー。");
                crimsonLagoon.setDurationMinutes(115);
                crimsonLagoon.setRating("R15");
                crimsonLagoon.setTrailerUrl("https://example.com/trailer/crimson");
                crimsonLagoon.setTags(Set.of("ミステリー", "サスペンス"));
                crimsonLagoon.setStatus(MovieStatus.NOW_SHOWING);
                movieRepository.save(crimsonLagoon);

                Movie silverStrings = new Movie();
                silverStrings.setTitle("シルバー・ストリングス");
                silverStrings.setImageUrl("/images/silver.png");
                silverStrings.setDescription("老舗楽器店を舞台にした音楽ヒューマン。");
                silverStrings.setDurationMinutes(122);
                silverStrings.setRating("G");
                silverStrings.setTrailerUrl("https://example.com/trailer/silver");
                silverStrings.setTags(Set.of("音楽", "ドラマ"));
                silverStrings.setStatus(MovieStatus.COMING_SOON);
                movieRepository.save(silverStrings);

                Movie desertBloom = new Movie();
                desertBloom.setTitle("デザート・ブルーム");
                desertBloom.setImageUrl("/images/desert.png");
                desertBloom.setDescription("砂漠の街で繰り広げられる家族の再生物語。");
                desertBloom.setDurationMinutes(108);
                desertBloom.setRating("PG12");
                desertBloom.setTrailerUrl("https://example.com/trailer/desert");
                desertBloom.setTags(Set.of("ドラマ"));
                desertBloom.setStatus(MovieStatus.NOW_SHOWING);
                movieRepository.save(desertBloom);

                Movie polarLight = new Movie();
                polarLight.setTitle("ポーラー・ライト");
                polarLight.setImageUrl("/images/polar.png");
                polarLight.setDescription("極地探検隊のドキュメンタリー風ドラマ。");
                polarLight.setDurationMinutes(99);
                polarLight.setRating("G");
                polarLight.setTrailerUrl("https://example.com/trailer/polar");
                polarLight.setTags(Set.of("ドキュメンタリー", "ドラマ"));
                polarLight.setStatus(MovieStatus.COMING_SOON);
                movieRepository.save(polarLight);

                Movie moonlitCafe = new Movie();
                moonlitCafe.setTitle("ムーンリット・カフェ");
                moonlitCafe.setImageUrl("/images/moonlit.png");
                moonlitCafe.setDescription("深夜カフェに集う人々の群像劇。");
                moonlitCafe.setDurationMinutes(112);
                moonlitCafe.setRating("PG12");
                moonlitCafe.setTrailerUrl("https://example.com/trailer/moonlit");
                moonlitCafe.setTags(Set.of("ドラマ"));
                moonlitCafe.setStatus(MovieStatus.NOW_SHOWING);
                movieRepository.save(moonlitCafe);

                Movie skyRunners = new Movie();
                skyRunners.setTitle("スカイ・ランナーズ");
                skyRunners.setImageUrl("/images/skyrunners.png");
                skyRunners.setDescription("若きパイロット達の競技飛行を描くスポーツドラマ。");
                skyRunners.setDurationMinutes(118);
                skyRunners.setRating("PG12");
                skyRunners.setTrailerUrl("https://example.com/trailer/skyrun");
                skyRunners.setTags(Set.of("スポーツ", "青春"));
                skyRunners.setStatus(MovieStatus.NOW_SHOWING);
                movieRepository.save(skyRunners);

                Movie pixelHeist = new Movie();
                pixelHeist.setTitle("ピクセル・ハイスト");
                pixelHeist.setImageUrl("/images/pixel.png");
                pixelHeist.setDescription("レトロゲームの世界にダイブする盗賊団の冒険。");
                pixelHeist.setDurationMinutes(104);
                pixelHeist.setRating("PG12");
                pixelHeist.setTrailerUrl("https://example.com/trailer/pixel");
                pixelHeist.setTags(Set.of("アクション", "ファンタジー"));
                pixelHeist.setStatus(MovieStatus.COMING_SOON);
                movieRepository.save(pixelHeist);

                Movie azurePromise = new Movie();
                azurePromise.setTitle("アジュール・プロミス");
                azurePromise.setImageUrl("/images/azure.png");
                azurePromise.setDescription("海辺の町で交わされた約束を巡るラブストーリー。");
                azurePromise.setDurationMinutes(101);
                azurePromise.setRating("G");
                azurePromise.setTrailerUrl("https://example.com/trailer/azure");
                azurePromise.setTags(Set.of("ロマンス", "ドラマ"));
                azurePromise.setStatus(MovieStatus.NOW_SHOWING);
                movieRepository.save(azurePromise);

                Movie ironLegacy = new Movie();
                ironLegacy.setTitle("アイアン・レガシー");
                ironLegacy.setImageUrl("/images/iron.png");
                ironLegacy.setDescription("鉄工所を継ぐ若者の挑戦を描くヒューマン。");
                ironLegacy.setDurationMinutes(119);
                ironLegacy.setRating("PG12");
                ironLegacy.setTrailerUrl("https://example.com/trailer/iron");
                ironLegacy.setTags(Set.of("ドラマ"));
                ironLegacy.setStatus(MovieStatus.NOW_SHOWING);
                movieRepository.save(ironLegacy);

                ZoneId zone = ZoneId.of("Asia/Tokyo");
                ZonedDateTime baseDay = ZonedDateTime.now(zone).withMinute(0).withSecond(0).withNano(0);
                if (baseDay.getHour() > 9) {
                    baseDay = baseDay.plusDays(1);
                }
                baseDay = baseDay.withHour(9);

                screeningRepository.saveAll(List.of(
                        buildScreening(neonCarbon, "SCREEN-1", slot(baseDay, 0, 9), BigDecimal.valueOf(1800)),
                        buildScreening(neonCarbon, "SCREEN-2", slot(baseDay, 0, 11), BigDecimal.valueOf(1800)),
                        buildScreening(emeraldOdyssey, "SCREEN-3", slot(baseDay, 0, 13), BigDecimal.valueOf(1600)),
                        buildScreening(midnightExpress, "SCREEN-4", slot(baseDay, 0, 15), BigDecimal.valueOf(1900)),
                        buildScreening(auroraWaltz, "SCREEN-5", slot(baseDay, 0, 17), BigDecimal.valueOf(1700)),
                        buildScreening(stardustKids, "SCREEN-1", slot(baseDay, 0, 19), BigDecimal.valueOf(1500)),
                        buildScreening(cyberGarden, "SCREEN-2", slot(baseDay, 0, 21), BigDecimal.valueOf(1750)),
                        buildScreening(crimsonLagoon, "SCREEN-3", slot(baseDay, 0, 23), BigDecimal.valueOf(1900)),
                        buildScreening(silverStrings, "SCREEN-4", slot(baseDay, 1, 9), BigDecimal.valueOf(1600)),
                        buildScreening(desertBloom, "SCREEN-5", slot(baseDay, 1, 11), BigDecimal.valueOf(1700)),
                        buildScreening(polarLight, "SCREEN-1", slot(baseDay, 1, 13), BigDecimal.valueOf(1400)),
                        buildScreening(moonlitCafe, "SCREEN-2", slot(baseDay, 1, 15), BigDecimal.valueOf(1650)),
                        buildScreening(skyRunners, "SCREEN-3", slot(baseDay, 1, 17), BigDecimal.valueOf(1850)),
                        buildScreening(pixelHeist, "SCREEN-4", slot(baseDay, 1, 19), BigDecimal.valueOf(1500)),
                        buildScreening(azurePromise, "SCREEN-5", slot(baseDay, 1, 21), BigDecimal.valueOf(1500)),
                        buildScreening(ironLegacy, "SCREEN-1", slot(baseDay, 1, 23), BigDecimal.valueOf(1700))
                ));
            }

            List<String> screens = List.of("SCREEN-1", "SCREEN-2", "SCREEN-3", "SCREEN-4", "SCREEN-5");
            for (String screen : screens) {
                if (seatRepository.findByScreenNameOrderByRowLabelAscSeatNumberAsc(screen).isEmpty()) {
                    Map<String, List<Integer>> layout = screen1Layout();
                    layout.forEach((row, numbers) -> numbers.forEach(num -> {
                        Seat seat = new Seat();
                        seat.setScreenName(screen);
                        seat.setRowLabel(row);
                        seat.setSeatNumber(num);
                        seatRepository.save(seat);
                    }));
                }
            }
        };
    }

    private AppUser buildUser(String email, String name, String rawPassword, Role role) {
        AppUser u = new AppUser();
        u.setEmail(email);
        u.setName(name);
        u.setPassword(passwordEncoder.encode(rawPassword));
        u.setRole(role);
        return u;
    }

    private Screening buildScreening(Movie movie, String screen, ZonedDateTime start, BigDecimal price) {
        Screening s = new Screening();
        s.setMovie(movie);
        s.setScreenName(screen);
        s.setStartAt(start);
        s.setEndAt(start.plusMinutes(movie.getDurationMinutes() == null ? 120 : movie.getDurationMinutes()));
        s.setStatus(ScreeningStatus.SCHEDULED);
        s.setBasePrice(price);
        return s;
    }

    private ZonedDateTime slot(ZonedDateTime baseDay, int dayOffset, int hour) {
        return baseDay.plusDays(dayOffset).withHour(hour);
    }

    private Map<String, List<Integer>> screen1Layout() {
        Map<String, List<Integer>> layout = new LinkedHashMap<>();
        layout.put("A", range(6, 18));
        layout.put("B", range(6, 18));
        layout.put("C", range(6, 18));
        layout.put("D", range(6, 18));
        layout.put("E", range(4, 20));
        layout.put("F", range(4, 20));
        layout.put("G", range(4, 20));
        layout.put("H", range(4, 20));
        layout.put("I", range(4, 20));
        layout.put("J", range(4, 20));
        layout.put("K", range(4, 20));
        layout.put("L", range(4, 20));
        layout.put("M", range(1, 10));
        layout.put("N", range(1, 10));
        layout.put("O", range(1, 10));
        layout.put("P", range(1, 4));
        layout.put("Q", range(1, 4));
        return layout;
    }

    private static List<Integer> range(int startInclusive, int endInclusive) {
        return java.util.stream.IntStream.rangeClosed(startInclusive, endInclusive).boxed().toList();
    }
}
