package com.google.android.stardroid.activities;

import static org.junit.Assert.assertEquals;

import java.util.Locale;

import org.junit.Test;

public class DiagnosticActivityFormatTest {

  @Test
  public void formatArrayValues_nullOrEmpty_returnsEmptyStringWithoutThrowing() {
    assertEquals("", DiagnosticActivity.formatArrayValues(null));
    assertEquals("", DiagnosticActivity.formatArrayValues(new float[0]));
  }

  @Test
  public void formatArrayValues_singleAndMultipleValues_formatsWithDotDecimalInAnyLocale() {
    Locale previous = Locale.getDefault();
    try {
      Locale.setDefault(Locale.GERMANY);
      assertEquals("1.23", DiagnosticActivity.formatArrayValues(new float[] {1.234f}));
      assertEquals(
          "1.23,-4.50,0.00",
          DiagnosticActivity.formatArrayValues(new float[] {1.234f, -4.5f, 0.0f}));
    } finally {
      Locale.setDefault(previous);
    }
  }
}
