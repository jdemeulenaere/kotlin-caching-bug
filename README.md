Sample app to reproduce a Kotlin compiler caching
bug ([KT-85074](https://youtrack.jetbrains.com/issue/KT-85074/Kotlin-compiler-incorrectly-caches-build-result-when-using-anonymous-classes)),
reproducible on Kotlin 2.3.20 and earlier.

To reproduce:

1. Run `./gradlew build`
2. Uncomment `bar` in [Foo.kt](api/src/main/kotlin/Foo.kt) without implementing it
   in [FooImpl.kt](impl/src/main/kotlin/FooImpl.kt)
3. Run `./gradlew build` again. Build succeeds, but it should fail.
4. Run `./gradlew build --rerun-tasks`. Build fails as expected.