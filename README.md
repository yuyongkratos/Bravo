# Bravo

算法学习记录，Java 21 + Maven + JUnit 5。

## 目录结构

```
src/main/java/com/bravo/algorithm/
├── array/        数组与双指针
├── binarysearch/ 二分查找
├── bit/          位运算
├── backtracking/ 回溯
├── dp/           动态规划
├── graph/        图
├── greedy/       贪心
├── hash/         哈希表
├── linkedlist/   链表
├── math/         数学
├── queue/        队列与单调队列
├── sort/         排序
├── stack/        栈与单调栈
├── string/       字符串
└── tree/         树与二叉树
```

测试位于 `src/test/java` 下对应包中。

## 常用命令

```bash
mvn test          # 运行全部测试
mvn compile       # 编译
mvn test -Dtest=BinarySearchTest   # 运行单个测试类
```

> 注意：`pom.xml` 使用 Java 21（`maven.compiler.release=21`），命令行执行前请确保 `JAVA_HOME` 指向 JDK 21。
