package ch.unibas.medizin.dynamicreports.report.builder.column;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.io.Serial;

import org.junit.jupiter.api.Test;

import ch.unibas.medizin.dynamicreports.report.base.DRField;
import ch.unibas.medizin.dynamicreports.report.base.datatype.AbstractDataType;

public class ColumnsTest {

  @Test
  public void columnWithCustomDataTypeUsesDataTypeForField() {
    final MoneyType moneyType = new MoneyType();

    final TextColumnBuilder<Money> column = Columns.column("Amount", "amount", moneyType);

    final DRField<?> field = (DRField<?>) column.getComponent().getValueExpression();
    assertEquals("amount", field.getName());
    assertEquals(Money.class, field.getValueClass());
    assertSame(moneyType, field.getDataType());
    assertSame(moneyType, column.getComponent().getDataType());
  }

  private record Money(long cents) {
  }

  private static class MoneyType extends AbstractDataType<Money, Money> {
    @Serial
    private static final long serialVersionUID = 1L;
  }
}
