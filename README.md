# Secret Operation: Time Adjustment (JavaBasics_Task_211_V0.1)

## 📖 Description
In mission planning, precision is paramount. This project demonstrates how to adjust a pre-defined point in time using the Java Time API. Starting with an initial briefing timestamp, the application applies sequential modifications — adding hours and subtracting minutes — to calculate the final operational start time.

## 📋 Requirements Compliance
- **LocalDateTime Initialization**: Sets `missionBriefing` to June 1, 2025, at 14:00.
- **Time Arithmetic**: Applies a 2-hour addition and a 30-minute subtraction.
- **Immutability Principle**: Correctly handles object state by capturing the result in `finalMissionTime`.
- **Goal**: Master sequential time modifications in Java.

## 🚀 Architectural Stack
- Java 8+ (java.time.LocalDateTime)

## 🏗️ Implementation Details
The application utilizes the immutable nature of `LocalDateTime`. Each modification method (like `plusHours`) generates a new instance. By chaining these methods, we move from the initial briefing time to the final mission time in a single, readable line of code.

## 📋 Expected result
```text
Final Mission Start Time: 2025-06-01T15:30
```

## 💻 Code Example

Project Structure:

    src/com/yurii/pavlenko/
                    └── Solution.java

Code
```java
package com.yurii.pavlenko;

import java.time.LocalDateTime;

public class Solution {

    public static void main(String[] args) {

        LocalDateTime missionBriefing = LocalDateTime.of(2025, 6, 1, 14, 0);
        LocalDateTime finalMissionTime = missionBriefing.plusHours(2).minusMinutes(30);

        System.out.println("Final Mission Start Time: " + finalMissionTime);
    }
}
```

## ⚖️ License
This project is licensed under the **MIT License**.

Copyright (c) 2026 Yurii Pavlenko

Permission is hereby granted, free of charge, to any person obtaining a copy of this software and associated documentation files...

License: [MIT](LICENSE)
