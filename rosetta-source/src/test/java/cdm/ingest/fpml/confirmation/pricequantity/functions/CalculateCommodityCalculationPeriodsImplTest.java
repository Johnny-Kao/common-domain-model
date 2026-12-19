package cdm.ingest.fpml.confirmation.pricequantity.functions;

import com.rosetta.model.lib.records.Date;
import fpml.consolidated.com.CommodityCalculationPeriodsSchedule;
import fpml.consolidated.fpmlenum.PeriodExtendedEnum;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class CalculateCommodityCalculationPeriodsImplTest {

    private final CalculateCommodityCalculationPeriodsImpl function =
            new CalculateCommodityCalculationPeriodsImpl();

    @Test
    void rejectsUnsupportedPeriodBeforeEnteringTheScheduleLoop() {
        CommodityCalculationPeriodsSchedule schedule = CommodityCalculationPeriodsSchedule.builder()
                .setPeriod(PeriodExtendedEnum.T)
                .setPeriodMultiplier(1)
                .build();

        assertThrows(IllegalArgumentException.class, () ->
                function.evaluate(schedule, Date.of(2025, 1, 1), Date.of(2026, 1, 1)));
    }

    @Test
    void rejectsZeroPeriodMultiplier() {
        CommodityCalculationPeriodsSchedule schedule = CommodityCalculationPeriodsSchedule.builder()
                .setPeriod(PeriodExtendedEnum.M)
                .setPeriodMultiplier(0)
                .build();

        assertThrows(IllegalArgumentException.class, () ->
                function.evaluate(schedule, Date.of(2025, 1, 1), Date.of(2026, 1, 1)));
    }

    @Test
    void rejectsNegativePeriodMultiplier() {
        CommodityCalculationPeriodsSchedule schedule = CommodityCalculationPeriodsSchedule.builder()
                .setPeriod(PeriodExtendedEnum.D)
                .setPeriodMultiplier(-1)
                .build();

        assertThrows(IllegalArgumentException.class, () ->
                function.evaluate(schedule, Date.of(2025, 1, 1), Date.of(2026, 1, 1)));
    }
}
