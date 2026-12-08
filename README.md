# SQL practice

These exercises come from the Revature (RevPro) training curriculum I completed in June to August 2023. Revature provided each exercise's starter project, instructions (README) and unit tests; the solutions are my own work. Each folder was originally its own repository and is now combined here to keep my GitHub organized.

Each folder is a small Maven project that runs SQL against an in-memory H2 database through JDBC, with JUnit tests that check the result. The SQL I wrote is in the folder's `.sql` file(s).

## Exercises (in the order I completed them)

| Topic | Folder |
|---|---|
| CreateTable | [CreateTable](CreateTable/) |
| DropTable | [DropTable](DropTable/) |
| AlterTable | [AlterTable](AlterTable/) |
| Truncate | [Truncate](Truncate/) |
| PrimaryKey | [PrimaryKey](PrimaryKey/) |
| ForeignKey | [ForeignKey](ForeignKey/) |
| Insert | [Insert](Insert/) |
| Update | [Update](Update/) |
| Delete | [Delete](Delete/) |
| SelectAll | [SelectAll](SelectAll/) |
| SelectColumns | [SelectColumns](SelectColumns/) |
| SelectWhere | [SelectWhere](SelectWhere/) |
| SelectWhereAndOr | [SelectWhereAndOr](SelectWhereAndOr/) |
| OrderBy | [OrderBy](OrderBy/) |
| GroupBy | [GroupBy](GroupBy/) |
| AggregateFunctions | [AggregateFunctions](AggregateFunctions/) |
| InnerJoin | [InnerJoin](InnerJoin/) |
| OuterJoin | [OuterJoin](OuterJoin/) |
| CreateView | [CreateView](CreateView/) |

## Running one

```bash
cd SelectAll
mvn test
```
