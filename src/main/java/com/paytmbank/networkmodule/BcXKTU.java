package com.paytmbank.networkmodule;

import com.paytmbank.networkmodule.utils.PBNetworkModule;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public abstract class BcXKTU {
    public static final ArrayList eszJ2B0a = new ArrayList();
    public static final Lazy aXYSYCVY = LazyKt.lazy(new Function0() { // from class: com.paytmbank.networkmodule.ROakya
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Integer.valueOf(BcXKTU.ivfTYNl());
        }
    });

    public static final String aXYSYCVY(Reader reader) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        StringBuilder sb2 = new StringBuilder();
        try {
            BufferedReader bufferedReader = new BufferedReader(reader);
            while (true) {
                String line = bufferedReader.readLine();
                if (line == null) {
                    break;
                }
                sb2.append(line);
                sb2.append("\n");
            }
            reader.close();
            bufferedReader.close();
        } catch (IOException e10) {
            e10.getMessage();
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void eLbhX59K(List list) {
        Objects.toString(list);
        eszJ2B0a.addAll(list);
    }

    public static final InputStreamReader eszJ2B0a(byte[] jsonBytes) {
        Intrinsics.checkNotNullParameter(jsonBytes, "jsonBytes");
        try {
            return new InputStreamReader(new Bt.AAnYcst(new ByteArrayInputStream(jsonBytes)));
        } catch (Exception e10) {
            e10.getMessage();
            return null;
        }
    }

    public static final int ivfTYNl() {
        return PBNetworkModule.getProvider().getMinCoresReqForBrotli();
    }

    public static boolean zDWsfFRp() {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        if (PBNetworkModule.getProvider() == null || iAvailableProcessors < ((Number) aXYSYCVY.getValue()).intValue()) {
            return false;
        }
        PBNetworkModule.getProvider().getMinCoresReqForBrotli();
        return true;
    }
}
