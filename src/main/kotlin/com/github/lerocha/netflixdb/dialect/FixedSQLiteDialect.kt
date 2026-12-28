package com.github.lerocha.netflixdb.dialect

import org.hibernate.community.dialect.SQLiteDialect
import org.hibernate.community.dialect.identity.SQLiteIdentityColumnSupport
import org.hibernate.dialect.identity.IdentityColumnSupport
import org.hibernate.engine.jdbc.dialect.spi.DialectResolutionInfo

/**
 * Works around a Hibernate 7.4 bug that creates `id` columns without a type, which SQLite then fills with nulls.
 *
 * Hibernate skips the identity type ("integer") when the lowercased CREATE TABLE statement already contains it, for
 * example because of an earlier integer column. An uppercase type never matches that check, so it is always written.
 */
class FixedSQLiteDialect(
    info: DialectResolutionInfo,
) : SQLiteDialect(info) {
    override fun getIdentityColumnSupport(): IdentityColumnSupport =
        object : SQLiteIdentityColumnSupport() {
            override fun getIdentityColumnString(type: Int): String = "INTEGER"
        }
}
