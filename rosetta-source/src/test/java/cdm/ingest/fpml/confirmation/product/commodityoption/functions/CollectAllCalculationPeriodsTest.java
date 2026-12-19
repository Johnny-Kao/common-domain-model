package cdm.ingest.fpml.confirmation.product.commodityoption.functions;

import fpml.consolidated.com.CommodityCalculationPeriodsSchedule;
import fpml.consolidated.com.CommodityOption;
import fpml.consolidated.shared.AdjustableDates;
import org.finos.cdm.functions.AbstractFunctionTest;
import org.junit.jupiter.api.Test;

import javax.inject.Inject;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CollectAllCalculationPeriodsTest extends AbstractFunctionTest {

    @Inject
    private CollectAllCalculationPeriodsSchedules schedulesFunction;

    @Inject
    private CollectAllCalculationPeriods periodsFunction;

    @Test
    void doesNotDuplicateCalculationPeriodsSchedule() {
        CommodityCalculationPeriodsSchedule schedule = CommodityCalculationPeriodsSchedule.builder()
                .setId("schedule-1")
                .build();
        CommodityOption option = CommodityOption.builder()
                .setCalculationPeriodsSchedule(schedule)
                .build();

        assertEquals(1, schedulesFunction.evaluate(option).size());
    }

    @Test
    void doesNotDuplicateCalculationPeriods() {
        CommodityOption option = CommodityOption.builder()
                .setCalculationPeriods(AdjustableDates.builder().build())
                .build();

        assertEquals(1, periodsFunction.evaluate(option).size());
    }
}
