# Лаб 16 — Тест дизайн

Спецификаци: `TicketPricing.java`-гийн Javadoc. Хүлээлтийг хэрэгжилтээс хуулалгүй, заасан насны үнэ, 20% нэмэгдэл, дараах 15% хөнгөлөлтөөс тооцов. Энэ файл тестийн кодоос өмнө тусдаа commit-д орно. Codex дизайныг бэлтгэсэн; AI-ийн оролцоог README-д тусгана.

## 1. EP ангиуд

| № | Анги | Муж | Хүлээгдэх үр дүн |
|---|---|---|---|
| E1 | Хүчингүй доод | age < 0 | IllegalArgumentException |
| E2 | Багачууд | 0 ≤ age ≤ 5 | 0 |
| E3 | Хүүхэд | 6 ≤ age ≤ 17 | 5000 |
| E4 | Том хүн | 18 ≤ age ≤ 64 | 10000 |
| E5 | Ахмад | 65 ≤ age ≤ 120 | 4000 |
| E6 | Хүчингүй дээд | age > 120 | IllegalArgumentException |

Нэмэлт хэмжигдэхүүн бүрийг тусад нь ангилсан; хүчинтэй ангиллуудын харилцан нөлөөг төлөвлөгөөний сүүлийн 16 мөр шалгана.

| № | Хэмжигдэхүүн | Муж/утга | Хүлээгдэх нөлөө |
|---|---|---|---|
| F1 | weekend | false | Нэмэгдэлгүй |
| F2 | weekend | true | Суурь үнэ дээр 20% нэмнэ |
| F3 | groupSize | < 1 | IllegalArgumentException |
| F4 | groupSize | 1–9 | Бүлгийн хөнгөлөлтгүй |
| F5 | groupSize | ≥ 10 | Нэмэгдлийн дараах үнээс 15% хасна |

Хоёр оролт зэрэг хүчингүй бол аль шалгалт түрүүлэхийг спецификаци заагаагүй. Иймд exception-ийн дараалал, мессежид шинэ шаардлага нэмээгүй. `int`-ийн хамгийн бага/их утга нь гаднах мужийн төлөөлөгч; хүчинтэй хамгийн их groupSize ч F5-д орно.

## 2. BVA заагууд

| Зааг | Тестлэх утгууд | Хүлээлт / шалтгаан |
|---|---|---|
| -1 / 0 | -1, 0, 1 | exception → 0 → 0 |
| 5 / 6 | 4, 5, 6, 7 | 0 → 0 → 5000 → 5000 |
| 17 / 18 | 16, 17, 18, 19 | 5000 → 5000 → 10000 → 10000 |
| 64 / 65 | 63, 64, 65, 66 | 10000 → 10000 → 4000 → 4000 |
| 120 / 121 | 119, 120, 121 | 4000 → 4000 → exception |
| groupSize 0 / 1 | -1, 0, 1 | exception → exception → хүчинтэй |
| groupSize 9 / 10 | 9, 10, 11 | Хөнгөлөлтгүй → 15% → 15% |
| weekend | false, true | Том хүний үнэ 10000 → 12000 |
| Нэмэгдэл + хөнгөлөлт | (30, true, 10) | 10000 + 2000 = 12000; 12000 × 85 / 100 = 10200 |
| Гаднах int утга | MIN_VALUE, MAX_VALUE | Насанд exception; MAX_VALUE бүлэг хүчинтэй |

Суурь үнэ 0, 5000, 10000, 4000 тул энэ оролтын мужид 20%, 15%-ийн тооцоо бутархай үлдэгдэлгүй. Хүрч болохгүй бутархай үнийн нэмэлт бодлого зохиогоогүй.

## 3. Тестийн төлөвлөгөө

Starter-ийн 8 тестийг хадгална. Доорх мөр бүр нэг параметртэй JUnit гүйцэтгэл; нийт 53 шинэ кейс. Методын нэрийг тестийн кодтой яг тааруулна.

| ID | JUnit метод | Дуудлага | Хүлээгдэх үр дүн | EP/BVA |
|---|---|---|---|---|
| T01 | `basePriceAtBoundaries` | `basePrice(0)` | 0 | E2–E5, BVA |
| T02 | `basePriceAtBoundaries` | `basePrice(1)` | 0 | E2–E5, BVA |
| T03 | `basePriceAtBoundaries` | `basePrice(4)` | 0 | E2–E5, BVA |
| T04 | `basePriceAtBoundaries` | `basePrice(5)` | 0 | E2–E5, BVA |
| T05 | `basePriceAtBoundaries` | `basePrice(6)` | 5000 | E2–E5, BVA |
| T06 | `basePriceAtBoundaries` | `basePrice(7)` | 5000 | E2–E5, BVA |
| T07 | `basePriceAtBoundaries` | `basePrice(16)` | 5000 | E2–E5, BVA |
| T08 | `basePriceAtBoundaries` | `basePrice(17)` | 5000 | E2–E5, BVA |
| T09 | `basePriceAtBoundaries` | `basePrice(18)` | 10000 | E2–E5, BVA |
| T10 | `basePriceAtBoundaries` | `basePrice(19)` | 10000 | E2–E5, BVA |
| T11 | `basePriceAtBoundaries` | `basePrice(63)` | 10000 | E2–E5, BVA |
| T12 | `basePriceAtBoundaries` | `basePrice(64)` | 10000 | E2–E5, BVA |
| T13 | `basePriceAtBoundaries` | `basePrice(65)` | 4000 | E2–E5, BVA |
| T14 | `basePriceAtBoundaries` | `basePrice(66)` | 4000 | E2–E5, BVA |
| T15 | `basePriceAtBoundaries` | `basePrice(119)` | 4000 | E2–E5, BVA |
| T16 | `basePriceAtBoundaries` | `basePrice(120)` | 4000 | E2–E5, BVA |
| T17 | `basePriceRejectsInvalidAge` | `basePrice(-2147483648)` | IllegalArgumentException | E1/E6 |
| T18 | `basePriceRejectsInvalidAge` | `basePrice(-1)` | IllegalArgumentException | E1/E6 |
| T19 | `basePriceRejectsInvalidAge` | `basePrice(121)` | IllegalArgumentException | E1/E6 |
| T20 | `basePriceRejectsInvalidAge` | `basePrice(2147483647)` | IllegalArgumentException | E1/E6 |
| T21 | `adultPriceAtGroupBoundaries` | `finalPrice(30, false, 1)` | 10000 | F1/F2, F4/F5 |
| T22 | `adultPriceAtGroupBoundaries` | `finalPrice(30, false, 9)` | 10000 | F1/F2, F4/F5 |
| T23 | `adultPriceAtGroupBoundaries` | `finalPrice(30, false, 10)` | 8500 | F1/F2, F4/F5 |
| T24 | `adultPriceAtGroupBoundaries` | `finalPrice(30, false, 11)` | 8500 | F1/F2, F4/F5 |
| T25 | `adultPriceAtGroupBoundaries` | `finalPrice(30, false, 2147483647)` | 8500 | F1/F2, F4/F5 |
| T26 | `adultPriceAtGroupBoundaries` | `finalPrice(30, true, 1)` | 12000 | F1/F2, F4/F5 |
| T27 | `adultPriceAtGroupBoundaries` | `finalPrice(30, true, 9)` | 12000 | F1/F2, F4/F5 |
| T28 | `adultPriceAtGroupBoundaries` | `finalPrice(30, true, 10)` | 10200 | F1/F2, F4/F5 |
| T29 | `adultPriceAtGroupBoundaries` | `finalPrice(30, true, 11)` | 10200 | F1/F2, F4/F5 |
| T30 | `adultPriceAtGroupBoundaries` | `finalPrice(30, true, 2147483647)` | 10200 | F1/F2, F4/F5 |
| T31 | `finalPriceRejectsInvalidGroup` | `finalPrice(30, false, -2147483648)` | IllegalArgumentException | F3 |
| T32 | `finalPriceRejectsInvalidGroup` | `finalPrice(30, false, -1)` | IllegalArgumentException | F3 |
| T33 | `finalPriceRejectsInvalidGroup` | `finalPrice(30, false, 0)` | IllegalArgumentException | F3 |
| T34 | `finalPriceRejectsInvalidAge` | `finalPrice(-2147483648, false, 1)` | IllegalArgumentException | E1/E6, F4 |
| T35 | `finalPriceRejectsInvalidAge` | `finalPrice(-1, false, 1)` | IllegalArgumentException | E1/E6, F4 |
| T36 | `finalPriceRejectsInvalidAge` | `finalPrice(121, false, 1)` | IllegalArgumentException | E1/E6, F4 |
| T37 | `finalPriceRejectsInvalidAge` | `finalPrice(2147483647, false, 1)` | IllegalArgumentException | E1/E6, F4 |
| T38 | `finalPriceCombinesAgeWeekendAndGroup` | `finalPrice(3, false, 9)` | 0 | E2–E5 × F1/F2 × F4/F5 |
| T39 | `finalPriceCombinesAgeWeekendAndGroup` | `finalPrice(3, false, 10)` | 0 | E2–E5 × F1/F2 × F4/F5 |
| T40 | `finalPriceCombinesAgeWeekendAndGroup` | `finalPrice(3, true, 9)` | 0 | E2–E5 × F1/F2 × F4/F5 |
| T41 | `finalPriceCombinesAgeWeekendAndGroup` | `finalPrice(3, true, 10)` | 0 | E2–E5 × F1/F2 × F4/F5 |
| T42 | `finalPriceCombinesAgeWeekendAndGroup` | `finalPrice(12, false, 9)` | 5000 | E2–E5 × F1/F2 × F4/F5 |
| T43 | `finalPriceCombinesAgeWeekendAndGroup` | `finalPrice(12, false, 10)` | 4250 | E2–E5 × F1/F2 × F4/F5 |
| T44 | `finalPriceCombinesAgeWeekendAndGroup` | `finalPrice(12, true, 9)` | 6000 | E2–E5 × F1/F2 × F4/F5 |
| T45 | `finalPriceCombinesAgeWeekendAndGroup` | `finalPrice(12, true, 10)` | 5100 | E2–E5 × F1/F2 × F4/F5 |
| T46 | `finalPriceCombinesAgeWeekendAndGroup` | `finalPrice(30, false, 9)` | 10000 | E2–E5 × F1/F2 × F4/F5 |
| T47 | `finalPriceCombinesAgeWeekendAndGroup` | `finalPrice(30, false, 10)` | 8500 | E2–E5 × F1/F2 × F4/F5 |
| T48 | `finalPriceCombinesAgeWeekendAndGroup` | `finalPrice(30, true, 9)` | 12000 | E2–E5 × F1/F2 × F4/F5 |
| T49 | `finalPriceCombinesAgeWeekendAndGroup` | `finalPrice(30, true, 10)` | 10200 | E2–E5 × F1/F2 × F4/F5 |
| T50 | `finalPriceCombinesAgeWeekendAndGroup` | `finalPrice(70, false, 9)` | 4000 | E2–E5 × F1/F2 × F4/F5 |
| T51 | `finalPriceCombinesAgeWeekendAndGroup` | `finalPrice(70, false, 10)` | 3400 | E2–E5 × F1/F2 × F4/F5 |
| T52 | `finalPriceCombinesAgeWeekendAndGroup` | `finalPrice(70, true, 9)` | 4800 | E2–E5 × F1/F2 × F4/F5 |
| T53 | `finalPriceCombinesAgeWeekendAndGroup` | `finalPrice(70, true, 10)` | 4080 | E2–E5 × F1/F2 × F4/F5 |
