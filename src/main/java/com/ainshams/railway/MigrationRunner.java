package com.ainshams.railway;

import org.flywaydb.core.Flyway;
import org.flywaydb.core.api.MigrationInfo;
import org.flywaydb.core.api.output.MigrateResult;

/**
 * Bonus Task 1 - runs the versioned Flyway migrations found in
 * src/main/resources/db/migration (V1, V2, V3).
 *
 * baselineOnMigrate + baselineVersion(0) lets Flyway adopt the existing
 * railway_db (already created by Hibernate) without losing any data.
 */
public class MigrationRunner {

    public static void main(String[] args) {
        Flyway flyway = Flyway.configure()
                .dataSource("jdbc:postgresql://localhost:5433/railway_db", "postgres", "12345678")
                .locations("classpath:db/migration")
                .baselineOnMigrate(true)
                .baselineVersion("0")
                .load();

        MigrateResult result = flyway.migrate();
        System.out.println("Migrations executed in this run: " + result.migrationsExecuted);
        System.out.println("Schema version now: " + result.targetSchemaVersion);

        System.out.println("---- Migration status ----");
        for (MigrationInfo info : flyway.info().all()) {
            System.out.println("V" + info.getVersion() + " | " + info.getDescription()
                    + " | " + info.getState());
        }
    }
}
