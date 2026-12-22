package com.danjonesapps.vocabr

import com.opencsv.bean.AbstractBeanField
import com.opencsv.bean.CsvBindByName
import com.opencsv.bean.CsvCustomBindByName
import java.time.Instant

data class VocabList(
    val id: String,
    val fileName: String,
    var termTypes: List<String>,
    var minListNumber: Int,
    var maxListNumber: Int,
    var cachedStats: VocabListStats? = null
)

class InstantConverter : AbstractBeanField<Instant?, String>() {
    override fun convert(value: String?): Instant? {
        return if (value.isNullOrBlank()) {
            null
        } else {
            Instant.parse(value.trim())
        }
    }
}

data class TermData(
    @CsvBindByName(column = "UNIQUE_ID")
    var uniqueId: Int = -1,  // GETS REWRITTEN ON LOAD IF MISSING
    @CsvBindByName(column = "TERM_LEARNT_SCORE")
    private var termLearntScore: Double = 0.0,
    @CsvBindByName(column = "DEF_LEARNT_SCORE")
    private var defLearntScore: Double = 0.0,
    @CsvBindByName(column = "TERM")
    private var term: String = "term",
    @CsvBindByName(column = "DEFINITION")
    private var definition: String = "definition",
    @CsvBindByName(column = "LIST_NUMBER")
    var listNumber: Int = -1, // GETS REWRITTEN ON LOAD IF MISSING
    @CsvBindByName(column = "TERM_TYPE")
    var termType: String = "term_type",
    @CsvCustomBindByName(column = "TERM_DATE_LAST_TESTED", converter = InstantConverter::class)
    private var termDateLastTested: Instant? = null,
    @CsvCustomBindByName(column = "DEF_DATE_LAST_TESTED", converter = InstantConverter::class)
    private var defDateLastTested: Instant? = null,
    @CsvBindByName(column = "TERM_TARGET_LEARNT_SCORE")
    private var termTargetLearntScore: Double? = null,
    @CsvBindByName(column = "DEF_TARGET_LEARNT_SCORE")
    private var defTargetLearntScore: Double? = null,
    @CsvBindByName(column = "EXAMPLE_1")
    var exampleOne: String? = null,
    @CsvBindByName(column = "EXAMPLE_2")
    var exampleTwo: String? = null,
    @CsvBindByName(column = "EXAMPLE_3")
    var exampleThree: String? = null,
    @CsvBindByName(column = "EXAMPLE_1_DEF")
    var exampleOneDef: String? = null,
    @CsvBindByName(column = "EXAMPLE_2_DEF")
    var exampleTwoDef: String? = null,
    @CsvBindByName(column = "EXAMPLE_3_DEF")
    var exampleThreeDef: String? = null,
    @CsvBindByName(column = "IPA")
    var ipa: String? = null,

    // not imported or exported
    private var termRememberingProbability: Double = 0.0,
    private var defRememberingProbability: Double = 0.0,

    private var termPredictedLearntScore: Double = 0.0,
    private var defPredictedLearntScore: Double = 0.0,

    private var termDueInstant: Instant? = null,
    private var defDueInstant: Instant? = null
) {
    fun learntScore(termFirst: Boolean): Double =
        if (termFirst) termLearntScore else defLearntScore

    fun setLearntScore(termFirst: Boolean, value: Double) {
        if (termFirst) {
            termLearntScore = value
        } else {
            defLearntScore = value
        }
    }

    fun dateLastTested(termFirst: Boolean): Instant? =
        if (termFirst) termDateLastTested else defDateLastTested

    fun setDateLastTested(termFirst: Boolean, value: Instant?) {
        if (termFirst) {
            termDateLastTested = value
        } else {
            defDateLastTested = value
        }
    }

    fun targetLearntScore(termFirst: Boolean): Double? =
        if (termFirst) termTargetLearntScore else defTargetLearntScore

    fun setTargetLearntScore(termFirst: Boolean, value: Double?) {
        if (termFirst) {
            termTargetLearntScore = value
        } else {
            defTargetLearntScore = value
        }
    }

    fun rememberingProbability(termFirst: Boolean): Double =
        if (termFirst) termRememberingProbability else defRememberingProbability

    fun setRememberingProbability(termFirst: Boolean, value: Double) {
        if (termFirst) {
            termRememberingProbability = value
        } else {
            defRememberingProbability = value
        }
    }

    fun predictedLearntScore(termFirst: Boolean): Double =
        if (termFirst) termPredictedLearntScore else defPredictedLearntScore

    fun setPredictedLearntScore(termFirst: Boolean, value: Double) {
        if (termFirst) {
            termPredictedLearntScore = value
        } else {
            defPredictedLearntScore = value
        }
    }

    fun dueInstant(termFirst: Boolean): Instant? =
        if (termFirst) termDueInstant else defDueInstant

    fun setDueInstant(termFirst: Boolean, value: Instant?) {
        if (termFirst) {
            termDueInstant = value
        } else {
            defDueInstant = value
        }
    }

    fun vocab(termFirst: Boolean): String =
        if (termFirst) term else definition

    fun vocabDef(termFirst: Boolean): String =
        if (termFirst) definition else term
}