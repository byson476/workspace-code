# 자바 스트림(Stream)이란?

Java Stream API는 데이터 처리 작업을 **함수형 프로그래밍 방식**으로 수행할 수 있도록 도와주는 Java 8의 핵심 기능입니다.

---

## ✨ 스트림의 정의

> 컬렉션, 배열 등의 데이터 소스를 **연속된 데이터 흐름(Stream)** 으로 바꿔서  
> 필터링, 매핑, 정렬 등의 작업을 **선언형 방식**으로 처리할 수 있게 해주는 API

---

## ⭐ 주요 특징

| 특징 | 설명 |
|------|------|
| 선언형 프로그래밍 | for/if 없이 처리 작업을 간결하게 표현 |
| 체이닝 처리 | 여러 연산을 연결하여 파이프라인 구성 |
| 원본 데이터 불변 | 데이터 소스 자체는 변경하지 않음 |
| 지연 연산(Lazy) | 최종 연산이 실행될 때 처리 수행 |
| 병렬 처리 지원 | parallelStream()으로 멀티코어 활용 |

---

## 🧩 스트림 처리 단계

> **Stream 생성 → 중간 연산(여러 개) → 최종 연산(1개)**

```java
List<String> list = List.of("apple", "banana", "kiwi");

list.stream()                      // Stream 생성
    .filter(s -> s.length() > 4)   // 중간 연산
    .map(String::toUpperCase)      // 중간 연산
    .forEach(System.out::println); // 최종 연산
```

출력:
```
APPLE
BANANA
```

---

## 🔧 중간 연산 (Intermediate)

| 연산 | 설명 |
|------|------|
| filter() | 조건에 맞는 요소만 추출 |
| map() | 데이터 변환 |
| sorted() | 정렬 |
| distinct() | 중복 제거 |
| limit(), skip() | 특정 범위만 처리 |

---

## 🏁 최종 연산 (Terminal)

| 연산 | 설명 |
|------|------|
| forEach() | 요소 소비(출력 등) |
| collect() | List/Set/Map 등으로 수집 |
| reduce() | 하나의 값으로 합침 |
| count() | 요소 개수 반환 |
| anyMatch(), allMatch() | 조건 검사 |

---

## 📌 요약 한 줄

> **스트림은 데이터를 간결하게, 선언적으로, 그리고 병렬로 처리할 수 있는 Java의 핵심 기술이다.**

---


