package net.one97.paytm.textscanner;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.Toast;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import com.paytmbank.walletnew.walletaddmoney.newdesign.utility.CJRWalletConstants;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import net.one97.paytm.R;
import net.one97.paytm.gtm.GTMLoader;
import net.one97.paytm.nativesdk.Constants.SDKConstants;
import net.one97.paytm.phoenix.viewmodel.pHS.gVZkz;
import net.one97.paytm.textscanner.TextScannerTestActivity;
import p454op.MY3jR;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\u000f\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\b\b\u0007\u0018\u0000 N2\u00020\u0001:\u0001OB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\b\u0010\u0003J\u000f\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\fJ\u001b\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J+\u0010\u0017\u001a\u00020\n2\b\u0010\u0014\u001a\u0004\u0018\u00010\n2\b\u0010\u0015\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0016\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u0003J\u0017\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\nH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010!\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\n2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\nH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010$\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\nH\u0002¢\u0006\u0004\b$\u0010\u001cJ\u0019\u0010'\u001a\u00020\u00042\b\u0010&\u001a\u0004\u0018\u00010%H\u0014¢\u0006\u0004\b'\u0010(J)\u0010-\u001a\u00020\u00042\u0006\u0010)\u001a\u00020\u001e2\u0006\u0010*\u001a\u00020\u001e2\b\u0010,\u001a\u0004\u0018\u00010+H\u0014¢\u0006\u0004\b-\u0010.J\u000f\u00100\u001a\u00020/H\u0016¢\u0006\u0004\b0\u00101R\u0016\u00105\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b3\u00104R\u0016\u00107\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b6\u00104R\u0016\u00109\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b8\u00104R\u0016\u0010;\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b:\u00104R\u0016\u0010=\u001a\u0002028\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b<\u00104R\u0016\u0010A\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020>8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bB\u0010@R\u0016\u0010G\u001a\u00020D8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bE\u0010FR\u001a\u0010K\u001a\b\u0012\u0004\u0012\u00020\n0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bI\u0010JR\u001a\u0010M\u001a\b\u0012\u0004\u0012\u00020\n0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bL\u0010J¨\u0006P"}, d2 = {"Lnet/one97/paytm/textscanner/TextScannerTestActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "", "hvhb3", "initViews", "d1Kf5", "wAaBOFLE", "kbvYIwF", "", "vZVj6pRS", "()Ljava/lang/String;", "x2wCHV", "", "yTRok27e", "()Ljava/util/Map;", "puVo4fuE", "gW1Jxr", "pVONR3", "length", "regex", "scannerType", "tsmgBj0M", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "cD2sVQK", "configJson", "fgJ48", "(Ljava/lang/String;)V", "scannedText", "", "resultLength", "validationMethod", "c7h0nDNJ", "(Ljava/lang/String;ILjava/lang/String;)V", "message", "z4RQA", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", CJRWalletConstants.REQUEST_CODE, SDKConstants.GA_KEY_RESULT_CODE, "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "onSupportNavigateUp", "()Z", "Landroid/widget/Button;", "njNibPNp", "Landroid/widget/Button;", "btnAlphabetic", "vo5p9AUA", "btnNumeric", "gmzPK", "btnAlphanumeric", "zYD7SXW6", "btnOpenTextScanner", "xINpNt2d", "btnCustomScan", "Landroid/widget/EditText;", "fdmP9GD", "Landroid/widget/EditText;", "etRegex", "vskcqLTQ", "etLength", "Landroid/widget/Spinner;", "pz7TsV", "Landroid/widget/Spinner;", "spinnerScannerType", "", "dNE3s", "[Ljava/lang/String;", "scannerTypes", "i2VlO", "scannerTypeLabels", "zigsCJW", "MY3jR", "Jarvis_paytmRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
public final class TextScannerTestActivity extends AppCompatActivity {

    /* JADX INFO: renamed from: fdmP9GD, reason: from kotlin metadata */
    public EditText etRegex;

    /* JADX INFO: renamed from: gmzPK, reason: from kotlin metadata */
    public Button btnAlphanumeric;

    /* JADX INFO: renamed from: njNibPNp, reason: from kotlin metadata */
    public Button btnAlphabetic;

    /* JADX INFO: renamed from: pz7TsV, reason: from kotlin metadata */
    public Spinner spinnerScannerType;

    /* JADX INFO: renamed from: vo5p9AUA, reason: from kotlin metadata */
    public Button btnNumeric;

    /* JADX INFO: renamed from: vskcqLTQ, reason: from kotlin metadata */
    public EditText etLength;

    /* JADX INFO: renamed from: xINpNt2d, reason: from kotlin metadata */
    public Button btnCustomScan;

    /* JADX INFO: renamed from: zYD7SXW6, reason: from kotlin metadata */
    public Button btnOpenTextScanner;
    public static final int ca3iT = 8;

    /* JADX INFO: renamed from: dNE3s, reason: from kotlin metadata */
    public final String[] scannerTypes = {"alphanumeric", "alphabetic", "numeric"};

    /* JADX INFO: renamed from: i2VlO, reason: from kotlin metadata */
    public final String[] scannerTypeLabels = {"Alphanumeric (A-Z, 0-9)", "Alphabetic (A-Z only)", "Numeric (0-9 only)"};

    public static final void csdTuPIG(TextScannerTestActivity textScannerTestActivity, View view) {
        Map mapYTRok27e = textScannerTestActivity.yTRok27e();
        textScannerTestActivity.fgJ48(StringsKt.trimIndent("\n                {\n                  \"length\": \"10\",\n                  \"scannerType\": \"alphanumeric\",\n                  \"subTitle\": \"Scan the 10-digit code\",\n                  \"confidenceLevel\": \"" + mapYTRok27e.get("confidenceLevel") + "\",\n                  \"processingIntervalMs\": \"" + mapYTRok27e.get("processingIntervalMs") + "\",\n                  \"minSampleCount\": \"" + mapYTRok27e.get("minSampleCount") + "\",\n                  \"maxSampleCount\": \"" + mapYTRok27e.get("maxSampleCount") + "\",\n                  \"frequencyAnalysisTimeoutMs\": \"" + mapYTRok27e.get("frequencyAnalysisTimeoutMs") + "\",\n                  \"regex\": \"\",\n                  \"help\": {\n                    \"image_url\": \"https://upload.wikimedia.org/wikipedia/donate/thumb/b/b6/WLE_Austria_Logo_%28no_text%29_local.svg/100px-WLE_Austria_Logo_%28no_text%29_local.svg.png\",\n                    \"title\": \"where to find the pattern?\",\n                    \"subtitle\": \"Look for: XXX##XXXXX. Codes can only be found inside bottle wrapper with the Paytm logo.\",\n                    \"knowmorelink\": \"https://en.wikipedia.org/wiki/Sprite_(drink)\"\n                  }\n                }\n            "));
    }

    public static final void dqdxF(TextScannerTestActivity textScannerTestActivity, View view) {
        textScannerTestActivity.cD2sVQK();
    }

    private final void gW1Jxr() {
        Button button = this.btnAlphabetic;
        Button button2 = null;
        if (button == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnAlphabetic");
            button = null;
        }
        button.setOnClickListener(new View.OnClickListener() { // from class: Kn.GU39Hcg
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TextScannerTestActivity.nDrscDv(this.njNibPNp, view);
            }
        });
        Button button3 = this.btnNumeric;
        if (button3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnNumeric");
            button3 = null;
        }
        button3.setOnClickListener(new View.OnClickListener() { // from class: Kn.HicDZW
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TextScannerTestActivity.xAtQNfA(this.njNibPNp, view);
            }
        });
        Button button4 = this.btnAlphanumeric;
        if (button4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnAlphanumeric");
            button4 = null;
        }
        button4.setOnClickListener(new View.OnClickListener() { // from class: Kn.JQAVH
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TextScannerTestActivity.csdTuPIG(this.njNibPNp, view);
            }
        });
        Button button5 = this.btnOpenTextScanner;
        if (button5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnOpenTextScanner");
            button5 = null;
        }
        button5.setOnClickListener(new View.OnClickListener() { // from class: Kn.Lx1jI
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TextScannerTestActivity.hob1ko(this.njNibPNp, view);
            }
        });
        Button button6 = this.btnCustomScan;
        if (button6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnCustomScan");
        } else {
            button2 = button6;
        }
        button2.setOnClickListener(new View.OnClickListener() { // from class: Kn.Bv3FS
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TextScannerTestActivity.dqdxF(this.njNibPNp, view);
            }
        });
    }

    public static final void hE6Cgm(DialogInterface dialogInterface, int i10) {
        dialogInterface.dismiss();
    }

    public static final void hob1ko(TextScannerTestActivity textScannerTestActivity, View view) {
        textScannerTestActivity.pVONR3();
    }

    private final void initViews() {
        this.btnAlphabetic = (Button) findViewById(R.id.btn_alphabetic_scanner);
        this.btnNumeric = (Button) findViewById(R.id.btn_numeric_scanner);
        this.btnAlphanumeric = (Button) findViewById(R.id.btn_alphanumeric_scanner);
        this.btnOpenTextScanner = (Button) findViewById(R.id.btn_open_text_scanner);
        this.btnCustomScan = (Button) findViewById(R.id.btn_custom_scan);
        this.etRegex = (EditText) findViewById(R.id.et_regex);
        this.etLength = (EditText) findViewById(R.id.et_length);
        this.spinnerScannerType = (Spinner) findViewById(R.id.spinner_scanner_type);
        puVo4fuE();
    }

    public static final void nDrscDv(TextScannerTestActivity textScannerTestActivity, View view) {
        Map mapYTRok27e = textScannerTestActivity.yTRok27e();
        textScannerTestActivity.fgJ48(StringsKt.trimIndent("\n                {\n                  \"length\": \"10\",\n                  \"scannerType\": \"alphabetic\",\n                  \"subTitle\": \"Scan 10 letter word (A-Z only)\",\n                  \"confidenceLevel\": \"" + mapYTRok27e.get("confidenceLevel") + "\",\n                  \"processingIntervalMs\": \"" + mapYTRok27e.get("processingIntervalMs") + "\",\n                  \"minSampleCount\": \"" + mapYTRok27e.get("minSampleCount") + "\",\n                  \"maxSampleCount\": \"" + mapYTRok27e.get("maxSampleCount") + "\",\n                  \"frequencyAnalysisTimeoutMs\": \"" + mapYTRok27e.get("frequencyAnalysisTimeoutMs") + "\",\n                  \"help\": {\n                    \"image_url\": \"https://www.bbassets.com/media/uploads/p/l/40113908_5-sting-energy-drink.jpg\",\n                    \"title\": \"where to find the word?\",\n                    \"subtitle\": \"Word can only be found at...\",\n                    \"knowmorelink\": \"https://en.wikipedia.org/wiki/Sting_Energy\"\n                  }\n                }\n            "));
    }

    public static final void sTQ00MK(TextScannerTestActivity textScannerTestActivity, String str, DialogInterface dialogInterface, int i10) {
        MY3jR.eszJ2B0a(textScannerTestActivity, str);
        Toast.makeText(textScannerTestActivity, "Text copied to clipboard", 0).show();
        dialogInterface.dismiss();
    }

    private final void z4RQA(String message) {
        Toast.makeText(this, message, 0).show();
    }

    public final void c7h0nDNJ(final String scannedText, int resultLength, String validationMethod) {
        new androidx.appcompat.app.AAnYcst.MY3jR(this).setTitle("Text Scanned Successfully").osx7Pl0E("Scanned Text: " + scannedText + "\nText Length: " + resultLength + "\nValidation Method: " + validationMethod).qLLw0g("Copy to Clipboard", new DialogInterface.OnClickListener() { // from class: Kn.VVpVRy
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                TextScannerTestActivity.sTQ00MK(this.njNibPNp, scannedText, dialogInterface, i10);
            }
        }).dUI84("Close", new DialogInterface.OnClickListener() { // from class: Kn.SFMiYa
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i10) {
                TextScannerTestActivity.hE6Cgm(dialogInterface, i10);
            }
        }).aXYSYCVY(true).uYRSwDm();
    }

    public final void cD2sVQK() {
        int i10;
        String strTrimIndent;
        String string;
        String string2;
        EditText editText = this.etLength;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etLength");
            editText = null;
        }
        Editable text = editText.getText();
        String string3 = (text == null || (string2 = text.toString()) == null) ? null : StringsKt.trim((CharSequence) string2).toString();
        EditText editText3 = this.etRegex;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etRegex");
            editText3 = null;
        }
        Editable text2 = editText3.getText();
        String string4 = (text2 == null || (string = text2.toString()) == null) ? null : StringsKt.trim((CharSequence) string).toString();
        String strVZVj6pRS = vZVj6pRS();
        if (TextUtils.isEmpty(string3)) {
            z4RQA("Length is required");
            EditText editText4 = this.etLength;
            if (editText4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etLength");
            } else {
                editText2 = editText4;
            }
            editText2.requestFocus();
            return;
        }
        if (string3 != null) {
            try {
                i10 = Integer.parseInt(string3);
            } catch (NumberFormatException unused) {
                z4RQA("Invalid length format");
                EditText editText5 = this.etLength;
                if (editText5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etLength");
                } else {
                    editText2 = editText5;
                }
                editText2.requestFocus();
                return;
            }
        } else {
            i10 = 0;
        }
        if (i10 <= 0) {
            z4RQA("Length must be greater than 0");
            EditText editText6 = this.etLength;
            if (editText6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("etLength");
            } else {
                editText2 = editText6;
            }
            editText2.requestFocus();
            return;
        }
        String strTsmgBj0M = tsmgBj0M(string3, string4, strVZVj6pRS);
        Map mapYTRok27e = yTRok27e();
        String str = string4;
        if (TextUtils.isEmpty(string4)) {
            strTrimIndent = StringsKt.trimIndent("\n                {\n                  \"length\": \"" + i10 + "\",\n                  \"scannerType\": \"" + strVZVj6pRS + "\",\n                  \"subTitle\": \"" + strTsmgBj0M + "\",\n                  \"confidenceLevel\": \"" + mapYTRok27e.get("confidenceLevel") + "\",\n                  \"processingIntervalMs\": \"" + mapYTRok27e.get("processingIntervalMs") + "\",\n                  \"minSampleCount\": \"" + mapYTRok27e.get("minSampleCount") + "\",\n                  \"maxSampleCount\": \"" + mapYTRok27e.get("maxSampleCount") + "\",\n                  \"frequencyAnalysisTimeoutMs\": \"" + mapYTRok27e.get("frequencyAnalysisTimeoutMs") + "\",\n                  \"help\": {\n                    \"image_url\": \"https://www.bbassets.com/media/uploads/p/l/40113908_5-sting-energy-drink.jpg\",\n                    \"title\": \"Custom length scanning\",\n                    \"subtitle\": \"Scan text of specified length\",\n                    \"knowmorelink\": \"https://en.wikipedia.org/wiki/Text_scanning\"\n                  }\n                }\n            ");
        } else {
            strTrimIndent = StringsKt.trimIndent("\n                {\n                  \"length\": \"" + i10 + "\",\n                  \"scannerType\": \"" + strVZVj6pRS + "\",\n                  \"subTitle\": \"" + strTsmgBj0M + "\",\n                  \"confidenceLevel\": \"" + mapYTRok27e.get("confidenceLevel") + "\",\n                  \"processingIntervalMs\": \"" + mapYTRok27e.get("processingIntervalMs") + "\",\n                  \"minSampleCount\": \"" + mapYTRok27e.get("minSampleCount") + "\",\n                  \"maxSampleCount\": \"" + mapYTRok27e.get("maxSampleCount") + "\",\n                  \"frequencyAnalysisTimeoutMs\": \"" + mapYTRok27e.get("frequencyAnalysisTimeoutMs") + "\",\n                  \"regex\": \"" + str + "\",\n                  \"help\": {\n                    \"image_url\": \"https://www.bbassets.com/media/uploads/p/l/40113908_5-sting-energy-drink.jpg\",\n                    \"title\": \"Custom pattern scanning\",\n                    \"subtitle\": \"Scan text matching your custom pattern\",\n                    \"knowmorelink\": \"https://en.wikipedia.org/wiki/Regular_expression\"\n                  }\n                }\n            ");
        }
        fgJ48(strTrimIndent);
    }

    public final void d1Kf5() {
        ArrayAdapter arrayAdapter = new ArrayAdapter(this, android.R.layout.simple_spinner_item, this.scannerTypeLabels);
        arrayAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        Spinner spinner = this.spinnerScannerType;
        Spinner spinner2 = null;
        if (spinner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spinnerScannerType");
            spinner = null;
        }
        spinner.setAdapter((SpinnerAdapter) arrayAdapter);
        Spinner spinner3 = this.spinnerScannerType;
        if (spinner3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spinnerScannerType");
            spinner3 = null;
        }
        spinner3.setSelection(0);
        Spinner spinner4 = this.spinnerScannerType;
        if (spinner4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spinnerScannerType");
        } else {
            spinner2 = spinner4;
        }
        spinner2.setOnItemSelectedListener(new AAnYcst());
    }

    public final void fgJ48(String configJson) {
        Intent intent = new Intent();
        intent.setClassName(getPackageName(), TextScannerWithScannerXActivity.class.getName());
        intent.putExtra("result_text", configJson.toString());
        startActivityForResult(intent, 1002);
    }

    public final void hvhb3() {
        Uri data = getIntent().getData();
        if (data != null) {
            data.getScheme();
            data.getHost();
            data.getPath();
            data.getQuery();
            data.toString();
        }
    }

    public final void kbvYIwF() {
        String str;
        String string;
        String string2;
        EditText editText = this.etLength;
        Button button = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etLength");
            editText = null;
        }
        Editable text = editText.getText();
        String string3 = (text == null || (string2 = text.toString()) == null) ? null : StringsKt.trim((CharSequence) string2).toString();
        EditText editText2 = this.etRegex;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etRegex");
            editText2 = null;
        }
        Editable text2 = editText2.getText();
        String string4 = (text2 == null || (string = text2.toString()) == null) ? null : StringsKt.trim((CharSequence) string).toString();
        String strVZVj6pRS = vZVj6pRS();
        if (!TextUtils.isEmpty(string3) && !TextUtils.isEmpty(string4)) {
            str = "Open Text Scanner (" + string3 + " chars, " + strVZVj6pRS + ", regex)";
        } else if (!TextUtils.isEmpty(string3)) {
            str = "Open Text Scanner (" + string3 + " chars, " + strVZVj6pRS + ")";
        } else if (TextUtils.isEmpty(string4)) {
            str = "Open Text Scanner (" + strVZVj6pRS + ")";
        } else {
            str = "Open Text Scanner (" + strVZVj6pRS + ", regex)";
        }
        Button button2 = this.btnOpenTextScanner;
        if (button2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnOpenTextScanner");
        } else {
            button = button2;
        }
        button.setText(str);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        String stringExtra;
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1002) {
            if (resultCode != -1) {
                if (resultCode == 0) {
                    z4RQA("Text scanning was cancelled");
                    return;
                }
                z4RQA("Unexpected result from text scanner: " + resultCode);
                return;
            }
            String stringExtra2 = data != null ? data.getStringExtra("scanned_text") : null;
            int intExtra = data != null ? data.getIntExtra("result_length", 0) : 0;
            if (data == null || (stringExtra = data.getStringExtra("validation_method")) == null) {
                stringExtra = SDKConstants.UNKNOWN;
            }
            Objects.toString(data != null ? data.getExtras() : null);
            if (stringExtra2 == null || stringExtra2.length() == 0) {
                z4RQA("No text was scanned - scannedText is null or empty");
            } else {
                c7h0nDNJ(stringExtra2, intExtra, stringExtra);
            }
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_text_scanner_test);
        ActionBar supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.f4bPf("Text Scanner Test");
            supportActionBar.sMxPLer(true);
        }
        hvhb3();
        initViews();
        gW1Jxr();
        wAaBOFLE();
        d1Kf5();
    }

    @Override // androidx.appcompat.app.AppCompatActivity
    public boolean onSupportNavigateUp() {
        onBackPressed();
        return true;
    }

    public final void pVONR3() {
        String strTrimIndent;
        String string;
        String string2;
        EditText editText = this.etLength;
        String string3 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etLength");
            editText = null;
        }
        Editable text = editText.getText();
        String string4 = (text == null || (string2 = text.toString()) == null) ? null : StringsKt.trim((CharSequence) string2).toString();
        EditText editText2 = this.etRegex;
        if (editText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etRegex");
            editText2 = null;
        }
        Editable text2 = editText2.getText();
        if (text2 != null && (string = text2.toString()) != null) {
            string3 = StringsKt.trim((CharSequence) string).toString();
        }
        String strVZVj6pRS = vZVj6pRS();
        String strTsmgBj0M = tsmgBj0M(string4, string3, strVZVj6pRS);
        Map mapYTRok27e = yTRok27e();
        String str = string4;
        String str2 = string3;
        if (!TextUtils.isEmpty(string3) && !TextUtils.isEmpty(str)) {
            int i10 = 0;
            if (str != null) {
                try {
                    i10 = Integer.parseInt(str);
                } catch (Exception unused) {
                }
            }
            strTrimIndent = StringsKt.trimIndent("\n                {\n                  \"length\": \"" + i10 + "\",\n                  \"scannerType\": \"" + strVZVj6pRS + "\",\n                  \"subTitle\": \"" + strTsmgBj0M + "\",\n                  \"confidenceLevel\": \"" + mapYTRok27e.get("confidenceLevel") + "\",\n                  \"processingIntervalMs\": \"" + mapYTRok27e.get("processingIntervalMs") + "\",\n                  \"minSampleCount\": \"" + mapYTRok27e.get("minSampleCount") + "\",\n                  \"maxSampleCount\": \"" + mapYTRok27e.get("maxSampleCount") + "\",\n                  \"frequencyAnalysisTimeoutMs\": \"" + mapYTRok27e.get("frequencyAnalysisTimeoutMs") + "\",\n                  \"regex\": \"" + str2 + "\",\n                  \"help\": {\n                    \"image_url\": \"https://www.bbassets.com/media/uploads/p/l/40113908_5-sting-energy-drink.jpg\",\n                    \"title\": \"Custom pattern scanning\",\n                    \"subtitle\": \"Scan text matching your custom pattern with specified length\",\n                    \"knowmorelink\": \"https://en.wikipedia.org/wiki/Regular_expression\"\n                  }\n                }\n            ");
        } else if (!TextUtils.isEmpty(str)) {
            int i11 = 10;
            if (str != null) {
                try {
                    i11 = Integer.parseInt(str);
                } catch (Exception unused2) {
                }
            }
            strTrimIndent = StringsKt.trimIndent("\n                {\n                  \"length\": \"" + i11 + "\",\n                  \"scannerType\": \"" + strVZVj6pRS + "\",\n                  \"subTitle\": \"" + strTsmgBj0M + "\",\n                  \"confidenceLevel\": \"" + mapYTRok27e.get("confidenceLevel") + "\",\n                  \"processingIntervalMs\": \"" + mapYTRok27e.get("processingIntervalMs") + "\",\n                  \"minSampleCount\": \"" + mapYTRok27e.get("minSampleCount") + "\",\n                  \"maxSampleCount\": \"" + mapYTRok27e.get("maxSampleCount") + "\",\n                  \"frequencyAnalysisTimeoutMs\": \"" + mapYTRok27e.get("frequencyAnalysisTimeoutMs") + "\",\n                  \"help\": {\n                    \"image_url\": \"https://www.bbassets.com/media/uploads/p/l/40113908_5-sting-energy-drink.jpg\",\n                    \"title\": \"Custom length scanning\",\n                    \"subtitle\": \"Scan text of specified length\",\n                    \"knowmorelink\": \"https://en.wikipedia.org/wiki/Text_scanning\"\n                  }\n                }\n            ");
        } else if (TextUtils.isEmpty(str2)) {
            Object obj = mapYTRok27e.get("confidenceLevel");
            Object obj2 = mapYTRok27e.get("processingIntervalMs");
            Object obj3 = mapYTRok27e.get("minSampleCount");
            Object obj4 = mapYTRok27e.get("maxSampleCount");
            Object obj5 = mapYTRok27e.get("frequencyAnalysisTimeoutMs");
            String lowerCase = x2wCHV().toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            strTrimIndent = StringsKt.trimIndent("\n                {\n                  \"length\": \"10\",\n                  \"scannerType\": \"" + strVZVj6pRS + "\",\n                  \"subTitle\": \"" + strTsmgBj0M + "\",\n                  \"confidenceLevel\": \"" + obj + "\",\n                  \"processingIntervalMs\": \"" + obj2 + "\",\n                  \"minSampleCount\": \"" + obj3 + "\",\n                  \"maxSampleCount\": \"" + obj4 + "\",\n                  \"frequencyAnalysisTimeoutMs\": \"" + obj5 + "\",\n                  \"help\": {\n                    \"image_url\": \"https://www.bbassets.com/media/uploads/p/l/40113908_5-sting-energy-drink.jpg\",\n                    \"title\": \"General text scanning\",\n                    \"subtitle\": \"Scan any " + lowerCase + " text\",\n                    \"knowmorelink\": \"https://en.wikipedia.org/wiki/Text_scanning\"\n                  }\n                }\n            ");
        } else {
            strTrimIndent = StringsKt.trimIndent("\n                {\n                  \"length\": \"20\",\n                  \"scannerType\": \"" + strVZVj6pRS + "\",\n                  \"subTitle\": \"" + strTsmgBj0M + "\",\n                  \"confidenceLevel\": \"" + mapYTRok27e.get("confidenceLevel") + "\",\n                  \"processingIntervalMs\": \"" + mapYTRok27e.get("processingIntervalMs") + "\",\n                  \"minSampleCount\": \"" + mapYTRok27e.get("minSampleCount") + "\",\n                  \"maxSampleCount\": \"" + mapYTRok27e.get("maxSampleCount") + "\",\n                  \"frequencyAnalysisTimeoutMs\": \"" + mapYTRok27e.get("frequencyAnalysisTimeoutMs") + "\",\n                  \"regex\": \"" + str2 + "\",\n                  \"help\": {\n                    \"image_url\": \"https://www.bbassets.com/media/uploads/p/l/40113908_5-sting-energy-drink.jpg\",\n                    \"title\": \"Regex pattern scanning\",\n                    \"subtitle\": \"Scan text matching your regex pattern\",\n                    \"knowmorelink\": \"https://en.wikipedia.org/wiki/Regular_expression\"\n                  }\n                }\n            ");
        }
        fgJ48(strTrimIndent);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0034  */
    public final String tsmgBj0M(String length, String regex, String scannerType) {
        String str;
        int iHashCode = scannerType.hashCode();
        if (iHashCode != -2000413939) {
            if (iHashCode != -1210506547) {
                if (iHashCode == -1144011793 && scannerType.equals("alphanumeric")) {
                    str = "alphanumeric text";
                } else {
                    str = "text";
                }
            } else if (scannerType.equals("alphabetic")) {
                str = "letters (A-Z)";
            } else {
                str = "text";
            }
        } else if (scannerType.equals("numeric")) {
            str = "numbers (0-9)";
        } else {
            str = "text";
        }
        if (!TextUtils.isEmpty(length) && !TextUtils.isEmpty(regex)) {
            return "Scan " + length + " character " + str + " matching pattern: " + regex;
        }
        if (TextUtils.isEmpty(length)) {
            if (TextUtils.isEmpty(regex)) {
                return "Scan any " + str + " (default 10 characters)";
            }
            return "Scan " + str + " matching pattern: " + regex;
        }
        int i10 = 0;
        if (length != null) {
            try {
                i10 = Integer.parseInt(length);
            } catch (Exception unused) {
            }
        }
        if (i10 <= 0) {
            return "Scan " + str;
        }
        if (i10 == 1) {
            return "Scan 1 character " + str;
        }
        return "Scan " + i10 + " characters " + str;
    }

    public final String vZVj6pRS() {
        Spinner spinner = this.spinnerScannerType;
        if (spinner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spinnerScannerType");
            spinner = null;
        }
        int selectedItemPosition = spinner.getSelectedItemPosition();
        if (selectedItemPosition < 0) {
            return "alphanumeric";
        }
        String[] strArr = this.scannerTypes;
        return selectedItemPosition < strArr.length ? strArr[selectedItemPosition] : "alphanumeric";
    }

    public final void wAaBOFLE() {
        EditText editText = this.etLength;
        EditText editText2 = null;
        if (editText == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etLength");
            editText = null;
        }
        editText.addTextChangedListener(new RFQ3AA8());
        EditText editText3 = this.etRegex;
        if (editText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("etRegex");
        } else {
            editText2 = editText3;
        }
        editText2.addTextChangedListener(new LNd998w());
    }

    public final String x2wCHV() {
        Spinner spinner = this.spinnerScannerType;
        if (spinner == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spinnerScannerType");
            spinner = null;
        }
        int selectedItemPosition = spinner.getSelectedItemPosition();
        if (selectedItemPosition < 0) {
            return "Alphanumeric (A-Z, 0-9)";
        }
        String[] strArr = this.scannerTypeLabels;
        return selectedItemPosition < strArr.length ? strArr[selectedItemPosition] : "Alphanumeric (A-Z, 0-9)";
    }

    public final Map yTRok27e() {
        return MapsKt.mapOf(TuplesKt.to("confidenceLevel", GTMLoader.pGHyP().kHUok5hr("confidenceLevel", "0.30")), TuplesKt.to("processingIntervalMs", GTMLoader.pGHyP().kHUok5hr("processingIntervalMs", "100")), TuplesKt.to("minSampleCount", GTMLoader.pGHyP().kHUok5hr("minSampleCount", "5")), TuplesKt.to("maxSampleCount", GTMLoader.pGHyP().kHUok5hr("maxSampleCount", "10")), TuplesKt.to("frequencyAnalysisTimeoutMs", GTMLoader.pGHyP().kHUok5hr("frequencyAnalysisTimeoutMs", "4000")));
    }

    public static final void xAtQNfA(TextScannerTestActivity textScannerTestActivity, View view) {
        Map mapYTRok27e = textScannerTestActivity.yTRok27e();
        textScannerTestActivity.fgJ48(StringsKt.trimIndent("\n                {\n                  \"length\": \"16\",\n                  \"scannerType\": \"numeric\",\n                  \"subTitle\": \"Scan 16 digit number (spaces auto-removed)\",\n                  \"confidenceLevel\": \"" + mapYTRok27e.get("confidenceLevel") + "\",\n                  \"processingIntervalMs\": \"" + mapYTRok27e.get("processingIntervalMs") + gVZkz.yHAE + mapYTRok27e.get("minSampleCount") + "\",\n                  \"maxSampleCount\": \"" + mapYTRok27e.get("maxSampleCount") + "\",\n                  \"frequencyAnalysisTimeoutMs\": \"" + mapYTRok27e.get("frequencyAnalysisTimeoutMs") + "\",\n                  \"help\": {\n                    \"image_url\": \"https://www.bbassets.com/media/uploads/p/l/40113908_5-sting-energy-drink.jpg\",\n                    \"title\": \"where to find the number?\",\n                    \"subtitle\": \"Number can have spaces between digits...\",\n                    \"knowmorelink\": \"https://en.wikipedia.org/wiki/Sting_Energy\"\n                  }\n                }\n            "));
    }

    public final void puVo4fuE() {
        Uri data = getIntent().getData();
        if (data != null) {
            String queryParameter = data.getQueryParameter("length");
            String queryParameter2 = data.getQueryParameter("regex");
            String queryParameter3 = data.getQueryParameter("scannerType");
            data.getQueryParameter(gVZkz.bwpywKMTgL);
            Spinner spinner = null;
            if (queryParameter != null && queryParameter.length() != 0) {
                EditText editText = this.etLength;
                if (editText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etLength");
                    editText = null;
                }
                editText.setText(queryParameter);
            }
            if (queryParameter2 != null && queryParameter2.length() != 0) {
                EditText editText2 = this.etRegex;
                if (editText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("etRegex");
                    editText2 = null;
                }
                editText2.setText(queryParameter2);
            }
            if (queryParameter3 != null && queryParameter3.length() != 0) {
                String[] strArr = this.scannerTypes;
                String lowerCase = queryParameter3.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                int iIndexOf = ArraysKt.indexOf(strArr, lowerCase);
                if (iIndexOf >= 0) {
                    Spinner spinner2 = this.spinnerScannerType;
                    if (spinner2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("spinnerScannerType");
                    } else {
                        spinner = spinner2;
                    }
                    spinner.setSelection(iIndexOf);
                }
            }
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class AAnYcst implements AdapterView.OnItemSelectedListener {
        public AAnYcst() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i10, long j10) {
            TextScannerTestActivity.this.kbvYIwF();
            String str = TextScannerTestActivity.this.scannerTypes[i10];
            String str2 = TextScannerTestActivity.this.scannerTypeLabels[i10];
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class LNd998w implements TextWatcher {
        public LNd998w() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextScannerTestActivity.this.kbvYIwF();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }

    /* JADX INFO: compiled from: Obfuscated */
    public static final class RFQ3AA8 implements TextWatcher {
        public RFQ3AA8() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextScannerTestActivity.this.kbvYIwF();
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i10, int i11, int i12) {
        }
    }
}
