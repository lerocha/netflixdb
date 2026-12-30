package com.github.lerocha.netflixdb.entity

import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.FetchType
import jakarta.persistence.Index
import jakarta.persistence.OneToMany
import jakarta.persistence.Table
import org.hibernate.annotations.Nationalized
import java.time.LocalDate
import java.util.Locale

@Entity
@Table(
    indexes = [
        Index(name = "idx_tv_show_title", columnList = "title", unique = true),
    ],
)
class TvShow : AbstractEntity() {
    @Nationalized
    @Column(length = 255, nullable = false, comment = "The TV show title")
    var title: String? = null

    @Nationalized
    @Column(length = 255, nullable = true, comment = "The TV show title in its original language")
    var originalTitle: String? = null

    @Column(nullable = true, comment = "Date when this title was released")
    var releaseDate: LocalDate? = null

    @Column(nullable = true, comment = "A flag that indicates if this title is available outside US")
    var availableGlobally: Boolean? = false

    @Column(length = 10, nullable = true, comment = "The original language/region of the TV show")
    var locale: Locale? = null

    @OneToMany(mappedBy = "tvShow", fetch = FetchType.LAZY)
    var seasons: MutableList<Season> = mutableListOf()
}
