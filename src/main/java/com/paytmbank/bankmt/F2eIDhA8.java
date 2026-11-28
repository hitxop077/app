package com.paytmbank.bankmt;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes10.dex */
public final class F2eIDhA8 {
    public static final F2eIDhA8 eszJ2B0a = new F2eIDhA8();

    public final String aXYSYCVY(Double d10) {
        if (d10 == null) {
            return "";
        }
        if (StringsKt.indexOf$default((CharSequence) ivfTYNl(d10.doubleValue()), ".", 0, false, 6, (Object) null) > 0) {
            if (d10.doubleValue() >= 1.0d || d10.doubleValue() <= 0.0d) {
                return eszJ2B0a(d10.doubleValue());
            }
            return "0" + eszJ2B0a(d10.doubleValue());
        }
        if (d10.doubleValue() >= 1.0d || d10.doubleValue() <= 0.0d) {
            return ivfTYNl(d10.doubleValue());
        }
        return "0" + ivfTYNl(d10.doubleValue());
    }

    public final String dUI84(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        DecimalFormat decimalFormat = new DecimalFormat("#.##", new DecimalFormatSymbols(Locale.ENGLISH));
        decimalFormat.setDecimalSeparatorAlwaysShown(false);
        try {
            return decimalFormat.format(Double.parseDouble(str));
        } catch (Exception unused) {
            return str;
        }
    }

    public final String eLbhX59K(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        try {
            return new DecimalFormat("0.00", DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(Double.parseDouble(amount));
        } catch (Exception unused) {
            return amount;
        }
    }

    public final String eszJ2B0a(double d10) {
        String str = new DecimalFormat("##,##,##,##,###.00", DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(d10);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String ivfTYNl(double d10) {
        String str = new DecimalFormat("##,##,##,##,###.##", DecimalFormatSymbols.getInstance(Locale.ENGLISH)).format(d10);
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final boolean oZ7qYn(String amount) {
        Intrinsics.checkNotNullParameter(amount, "amount");
        try {
            return !TextUtils.isEmpty(amount) && Double.parseDouble(amount) > 0.0d;
        } catch (NumberFormatException unused) {
            return false;
        }
    }

    public final String osx7Pl0E(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String strReplace = new Regex("[₹, ]").replace(str, "");
        int length = strReplace.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) strReplace.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        return new Regex("^\\s+").replace(strReplace.subSequence(i10, length + 1).toString(), "");
    }

    public final String qLLw0g(String str) {
        if (str == null) {
            return str;
        }
        int length = str.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = Intrinsics.compare((int) str.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        if (str.subSequence(i10, length + 1).toString().length() == 0) {
            return str;
        }
        int length2 = str.length() - 1;
        int i11 = 0;
        boolean z12 = false;
        while (i11 <= length2) {
            boolean z13 = Intrinsics.compare((int) str.charAt(!z12 ? i11 : length2), 32) <= 0;
            if (z12) {
                if (!z13) {
                    break;
                }
                length2--;
            } else if (z13) {
                i11++;
            } else {
                z12 = true;
            }
        }
        if (!StringsKt.startsWith$default(str.subSequence(i11, length2 + 1).toString(), "\"", false, 2, (Object) null)) {
            return str;
        }
        int length3 = str.length() - 1;
        int i12 = 0;
        boolean z14 = false;
        while (i12 <= length3) {
            boolean z15 = Intrinsics.compare((int) str.charAt(!z14 ? i12 : length3), 32) <= 0;
            if (z14) {
                if (!z15) {
                    break;
                }
                length3--;
            } else if (z15) {
                i12++;
            } else {
                z14 = true;
            }
        }
        if (!StringsKt.endsWith$default(str.subSequence(i12, length3 + 1).toString(), "\"", false, 2, (Object) null)) {
            return str;
        }
        try {
            String strReplace = new Regex("^[\"']+|[\"']+$").replace(str, "");
            if (strReplace == null) {
                return null;
            }
            int length4 = strReplace.length() - 1;
            int i13 = 0;
            boolean z16 = false;
            while (i13 <= length4) {
                boolean z17 = Intrinsics.compare((int) strReplace.charAt(!z16 ? i13 : length4), 32) <= 0;
                if (z16) {
                    if (!z17) {
                        break;
                    }
                    length4--;
                } else if (z17) {
                    i13++;
                } else {
                    z16 = true;
                }
            }
            return strReplace.subSequence(i13, length4 + 1).toString();
        } catch (Exception unused) {
            int length5 = str.length() - 1;
            int i14 = 0;
            boolean z18 = false;
            while (i14 <= length5) {
                boolean z19 = Intrinsics.compare((int) str.charAt(!z18 ? i14 : length5), 32) <= 0;
                if (z18) {
                    if (!z19) {
                        break;
                    }
                    length5--;
                } else if (z19) {
                    i14++;
                } else {
                    z18 = true;
                }
            }
            return str.subSequence(i14, length5 + 1).toString();
        } catch (Throwable th2) {
            int length6 = str.length() - 1;
            int i15 = 0;
            boolean z20 = false;
            while (i15 <= length6) {
                boolean z21 = Intrinsics.compare((int) str.charAt(!z20 ? i15 : length6), 32) <= 0;
                if (z20) {
                    if (!z21) {
                        break;
                    }
                    length6--;
                } else if (z21) {
                    i15++;
                } else {
                    z20 = true;
                }
            }
            str.subSequence(i15, length6 + 1).toString();
            throw th2;
        }
    }

    public final String rjljd6i(String priceStr) {
        Intrinsics.checkNotNullParameter(priceStr, "priceStr");
        try {
            String strOsx7Pl0E = osx7Pl0E(priceStr);
            return "Available Balance: ₹ " + aXYSYCVY(strOsx7Pl0E != null ? Double.valueOf(Double.parseDouble(strOsx7Pl0E)) : null);
        } catch (NumberFormatException | Exception unused) {
            return "";
        }
    }

    public final void zDWsfFRp(Activity activity) {
        if (activity != null) {
            Object systemService = activity.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            if (activity.getCurrentFocus() != null) {
                View currentFocus = activity.getCurrentFocus();
                Intrinsics.checkNotNull(currentFocus);
                if (currentFocus.getWindowToken() != null) {
                    View currentFocus2 = activity.getCurrentFocus();
                    inputMethodManager.hideSoftInputFromWindow(currentFocus2 != null ? currentFocus2.getWindowToken() : null, 2);
                }
            }
        }
    }

    public final String zPJpxWz(String priceStr) {
        Intrinsics.checkNotNullParameter(priceStr, "priceStr");
        try {
            String strOsx7Pl0E = osx7Pl0E(priceStr);
            return aXYSYCVY(strOsx7Pl0E != null ? Double.valueOf(Double.parseDouble(strOsx7Pl0E)) : null);
        } catch (NumberFormatException | Exception unused) {
            return "";
        }
    }
}
