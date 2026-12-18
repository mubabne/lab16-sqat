# Лаборатори 16 — Эцсийн нэгтгэсэн даалгавар

Ч. Мөнхбаяр — B242270045

F.CSA313, 2026-12-18. Ганцаарчилсан хувилбар.

## Ажлын орчин

Локал ажиллуулалт Windows дээр JDK 17, Maven ашигласан. Командын бүтэн гаралт [versions.txt](results/versions.txt):

```text
java version "17.0.12" 2024-07-16 LTS
Java(TM) SE Runtime Environment (build 17.0.12+8-LTS-286)
Java HotSpot(TM) 64-Bit Server VM (build 17.0.12+8-LTS-286, mixed mode, sharing)
Apache Maven 3.10.0 (c43a36b8d67be7e0805a411bc0898af1a51f5472)
Maven home: C:\Users\Dell G15\Desktop\Shutis\juniorYear\ProgrammingQuality\Lab001\.tools\apache-maven-3.10.0
Java version: 17.0.12, vendor: Oracle Corporation, runtime: C:\Program Files\Java\jdk-17
Default locale: en_US, platform encoding: Cp1252, time zone: Asia/Ulaanbaatar
OS name: "windows 11", version: "10.0", arch: "amd64", family: "windows"
```

GitHub Actions нь Starter-ийн `ubuntu-latest`, Temurin 17, `mvn -B verify` тохиргоогоор ажилласан. Локал ажиллуулалт ба GitHub Checks-ийн нотолгоог тусад нь хадгалсан. Codex тест дизайн, код, тайланг бэлтгэж, командуудыг ажиллуулсан.

## Тест дизайн

[test-design.md](test-design.md) нь насны 6 EP анги, weekend болон groupSize-ийн 5 нэмэлт анги, бүх гол зааг, 53 шинэ гүйцэтгэлийн төлөвлөгөөтэй. Дизайн `3b1d327` commit-д, тестүүд `6a4b781` commit-д орсон тул дизайн нь тестийн кодоос өмнө бий. Нас 6/65, groupSize 9/10, 120/121-ийн зааг болон 4 үнийн ангийн weekend × бүлгийн хослолыг яг үнээр шалгасан. Нас, бүлэг хоёулаа хүчингүй үед шалгалтын дараалал заагаагүй тул шинэ precedence бодлого нэмээгүй.

## Main-ийн хамгаалалт

Main-д PR, `build` status check, сүүлийн main-тай таарсан шалгалт шаардлагатай. Force push хориотой, bypass жагсаалт хоосон, solo хувилбарын required approvals нь 0. [Бодит тохиргоо](results/branch-protection.json) болон [шууд push-ийн татгалзалт](results/direct-push-rejected.txt)-д:

```text
GH013: Repository rule violations found for refs/heads/main.
Changes must be made through a pull request.
Required status check "build" is expected.
```

Түр README commit-ийг сервер хүлээж аваагүй; локал main-ийг `origin/main` руу буцаасан. Дараагийн код, үр дүн, тайлан PR-аар орсон.

## PR #1 — улаан тестээс засвар руу

[https://github.com/mubabne/lab16-sqat/pull/1](https://github.com/mubabne/lab16-sqat/pull/1)

Starter-ийн 8 тест бүгд ногоон, Line 18/18 буюу 100% байсан. Шинэ 53 кейс нэмэхэд [локал улаан гаралт](results/mvn-test-red.txt) болон [улаан CI](https://github.com/mubabne/lab16-sqat/actions/runs/50214688440)-д **61 тест, 13 failure, 0 error** гарсан. Checkstyle 0 зөрчилтэй байсан тул энэ нь хэв маягийн эсвэл орчны алдаа биш, oracle-ийн зөрүү юм.

| Алдаа | Starter-ийн мөр/код | Спецификаци | Барьсан тест ба улаан гаралт | Төрөл |
|---|---|---|---|---|
| B1 | 36: `age <= 6` | Үнэгүй нас 0–5; 6 нас 5000 | `basePriceAtBoundaries(...)[5]`, age=6: `expected: <5000> but was: <0>` | Доод үнийн зааг |
| B2 | 42: `age > 65` | Ахмадын үнэ 65 наснаас 4000 | `basePriceAtBoundaries(...)[13]`, age=65: `expected: <4000> but was: <10000>` | Ахмадын зааг |
| B3 | 55: `price + price / 20` | Weekend нэмэгдэл 20% | `adultPriceAtGroupBoundaries(...)[6]`, (30,true,1): `expected: <12000> but was: <10500>` | Хувийн тогтмол / томьёо |

13 унасан гүйцэтгэл нь 13 тусдаа алдаа биш. B1 ба B2 тус бүр нэг заагийн кейсийг, B3 нь 11 weekend кейсийг унагасан. Бүлгийн хөнгөлөлттэй weekend үнэ 10200 байх ёстой байхад 8925 болсон нь мөн B3-ын үр дагавар.

Засвар `e06d6ce` commit-д **зөвхөн TicketPricing.java**-гийн 3 мөрөөр хийгдсэн: `<= 5`, `>= 65`, `price + price * 20 / 100`. Тестүүдийн хүлээлт болон Starter-ийн 8 тестийг өөрчлөөгүй. [Зассан локал build](results/mvn-verify-fixed.txt) **61 тест, 0 failure, 0 error**, Checkstyle 0, Line 18/18, Branch 16/16 болсон; [ногоон CI](https://github.com/mubabne/lab16-sqat/actions/runs/50216029471)-тай тулгасан.

## Self-review

Self-review-ийн бодит сэтгэгдэл, хариу нь PR #1-д бий. Оролцооны хэлбэр: Codex-ийн тусламжтай 6 чиглэлийг шалгаж, 2 inline асуулт, үндэслэлтэй 2 хариу бичсэн; хамтрагч оролцоогүй.

| Олдвор / асуулт | Checklist | Шийдвэр |
|---|---|---|
| Хувийн завсрын үржвэр int хальж болох уу? | Зөв байдал / аюулгүй байдал | Одоогийн үнийн ангид 200000, 1020000 гэсэн дээд хязгаартай тул хальж болохгүй. groupSize-ийг үржүүлдэггүй; код өөрчлөх шаардлагагүй. |
| Нас, groupSize хоёулаа хүчингүй үед exception мессежийн дарааллыг тестлэх үү? | Тест / дизайн | Javadoc нь precedence заагаагүй. Тус тусын хүчингүй ангийг шалгасан 7 кейс хангалттай; мессежийн шинэ гэрээ түгжихгүй. |

## PR #2 — PIT мутацийн хэмжилт

[https://github.com/mubabne/lab16-sqat/pull/2](https://github.com/mubabne/lab16-sqat/pull/2)

| Үе | Generated | Killed | PIT score | Нотолгоо |
|---|---:|---:|---:|---|
| Алдаатай Starter, 8 тест | 31 | 23 | 74% | [pit-start](results/pit-start.txt) |
| Зассан код + спецификацийн тестүүд | 32 | 32 | 100% | [pit-before](results/pit-before.txt) |
| Part 4-ийн дараах хэмжилт | 32 | 32 | 100% | [pit-after](results/pit-after.txt) |

PIT-ийг цэвэр классгүй үед алдахгүйн тулд `mvn -B test-compile org.pitest:pitest-maven:mutationCoverage` гэж ажиллуулсан. Тестүүд ногоон болсон үед л mutation хэмжсэн. Эх ба зассан хэрэгжүүлэлт өөр тул мутантийн нийт тоог ижил гэж тааруулаагүй.

PR #1-ийн насны хоёр талын зааг, 0/120 зөвшөөрөх ба 121-ийг хориглох, groupSize 9/10, weekend-ийн яг үнийн шалгалтууд Part 4 эхлэхээс өмнө бүх мутантыг устгасан. Иймд устгах 2 амьд мутант үлдээгүй, нэмэлт тест шаардлагагүй байв. Дахин хэмжилтэд ижил код, тестийн багц 100% хэвээр байв.

[PIT-ийн эхний](results/pit-before-mutants.json) болон [давтан](results/pit-after-mutants.json) HTML тайлангаас гаргасан мөр бүрийн төлөв, устгасан тестийг хадгалсан. Давтан хэмжилтийн жишээ:

| Мөр / мутаци | Устгасан тест |
|---|---|
| 36: насны зааг өөрчлөх | `basePriceAtBoundaries[4]`, age=5 |
| 42: ахмадын зааг өөрчлөх | `basePriceAtBoundaries[13]`, age=65 |
| 55: үржих/хуваах оператор солих | `finalPriceCombinesAgeWeekendAndGroup[7]`, (12,true,9) = 6000 |
| 57: бүлгийн нөхцөлийг үргэлж үнэн болгох | `adultPriceAtGroupBoundaries[2]`, (false,9) = 10000 |

## Дахин ажиллуулах

```bash
mvn -B clean verify
mvn -B test-compile org.pitest:pitest-maven:mutationCoverage
```

JDK 17, Maven шаардлагатай. `results/` нь түүхэн нотолгоо; одоогийн багцын `mvn clean verify` ногоон. Public main-ийн шинэ clone дээр мөн 61 тест ногоон болсон: [бүтэн гаралт](results/fresh-clone-verify.txt). Үүний дараах PR #2 нь код, тестийг өөрчлөөгүй, хэмжилт ба тайлан нэмсэн.

## Дүгнэлт

EP нь насны бүх хүчинтэй, хүчингүй ангийг салгаж өгсөн. BVA нь 6 болон 65 насны хоёр өөр заагийн алдааг илрүүлсэн. Weekend-ийн яг үнийг шалгасан assert нь 20%-ийн оронд 5% нэмснийг барьсан. Starter-ийн 8 тест дунд утга болон сул өсөлтийн нөхцөл шалгасан тул эдгээр алдааг алдсан. Мөрийн 100% хамралт нь ажилласан кодыг хэмжсэн ч үр дүн зөвийг батлаагүй. PIT нь ногоон тестийн assertion хэр хүчтэйг өөрчлөгдсөн хэрэгжүүлэлтээр шалгасан. Спецификацийн 53 кейс нь зааг, exception, хосолсон үнийг шалгаснаар mutation хэмжилтийн сохор цэгийг багасгасан. Улаан тестийг эхлээд хадгалж, кодыг тусдаа commit-оор зассан түүх нь oracle-ийг нууж өөрчлөөгүйг шалгах боломж өгсөн. CI-ийн гурван хаалга ба checklist-ийн review нь өөр өөр төрлийн асуудлыг хянасан. Энэ хамралт, mutation-ийн тоо нь сонгосон код, мутацийн багцын хүрээний нотолгоо болохоос бүх боломжит алдаа байхгүй гэсэн баталгаа биш.
