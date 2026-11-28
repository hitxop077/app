package com.aa;

import com.aa.beans.EventResponse;
import java.io.Serializable;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes7.dex */
public interface AnumatiCallback extends Serializable {
    void onAnumatiError(String str, String str2);

    void onAnumatiEvent(String str, EventResponse eventResponse);
}
