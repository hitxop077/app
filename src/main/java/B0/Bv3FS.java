package B0;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.moduleinstall.ModuleAvailabilityResponse;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.OnFailureListener;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
public abstract class Bv3FS {
    public static final Feature aXYSYCVY;
    public static final Feature bsO5Vo;
    public static final Feature c1pvtY;
    public static final Feature dUI84;
    public static final Feature eImdmIyv;
    public static final Feature eLbhX59K;
    public static final com.google.android.gms.internal.mlkit_common.HicDZW eTQUrp;
    public static final Feature[] eszJ2B0a = new Feature[0];
    public static final Feature ivfTYNl;
    public static final Feature jAM6dcNA;
    public static final Feature mK94T;
    public static final Feature mTWLV;
    public static final Feature n84TFkA9;
    public static final com.google.android.gms.internal.mlkit_common.HicDZW nyeBEo;
    public static final Feature oZ7qYn;
    public static final Feature osx7Pl0E;
    public static final Feature oyaOvpOs;
    public static final Feature q1ORKN;
    public static final Feature qLLw0g;
    public static final Feature rJCQt16;
    public static final Feature rjljd6i;
    public static final Feature rtsRj;
    public static final Feature sMxPLer;
    public static final Feature uTIfLNK0;
    public static final Feature uYRSwDm;
    public static final Feature yxejkub;
    public static final Feature zDWsfFRp;
    public static final Feature zPJpxWz;

    static {
        Feature feature = new Feature("vision.barcode", 1L);
        aXYSYCVY = feature;
        Feature feature2 = new Feature("vision.custom.ica", 1L);
        eLbhX59K = feature2;
        Feature feature3 = new Feature("vision.face", 1L);
        zDWsfFRp = feature3;
        Feature feature4 = new Feature("vision.ica", 1L);
        ivfTYNl = feature4;
        Feature feature5 = new Feature("vision.ocr", 1L);
        osx7Pl0E = feature5;
        dUI84 = new Feature("mlkit.ocr.chinese", 1L);
        oZ7qYn = new Feature("mlkit.ocr.common", 1L);
        rjljd6i = new Feature("mlkit.ocr.devanagari", 1L);
        zPJpxWz = new Feature("mlkit.ocr.japanese", 1L);
        qLLw0g = new Feature("mlkit.ocr.korean", 1L);
        Feature feature6 = new Feature("mlkit.langid", 1L);
        q1ORKN = feature6;
        Feature feature7 = new Feature("mlkit.nlclassifier", 1L);
        uTIfLNK0 = feature7;
        Feature feature8 = new Feature("tflite_dynamite", 1L);
        uYRSwDm = feature8;
        Feature feature9 = new Feature("mlkit.barcode.ui", 1L);
        yxejkub = feature9;
        Feature feature10 = new Feature("mlkit.smartreply", 1L);
        mTWLV = feature10;
        rJCQt16 = new Feature("mlkit.image.caption", 1L);
        jAM6dcNA = new Feature("mlkit.docscan.detect", 1L);
        rtsRj = new Feature("mlkit.docscan.crop", 1L);
        oyaOvpOs = new Feature("mlkit.docscan.enhance", 1L);
        n84TFkA9 = new Feature("mlkit.docscan.ui", 1L);
        bsO5Vo = new Feature("mlkit.docscan.stain", 1L);
        sMxPLer = new Feature("mlkit.docscan.shadow", 1L);
        c1pvtY = new Feature("mlkit.quality.aesthetic", 1L);
        eImdmIyv = new Feature("mlkit.quality.technical", 1L);
        mK94T = new Feature("mlkit.segmentation.subject", 1L);
        com.google.android.gms.internal.mlkit_common.GU39Hcg gU39Hcg = new com.google.android.gms.internal.mlkit_common.GU39Hcg();
        gU39Hcg.eszJ2B0a("barcode", feature);
        gU39Hcg.eszJ2B0a("custom_ica", feature2);
        gU39Hcg.eszJ2B0a("face", feature3);
        gU39Hcg.eszJ2B0a("ica", feature4);
        gU39Hcg.eszJ2B0a("ocr", feature5);
        gU39Hcg.eszJ2B0a("langid", feature6);
        gU39Hcg.eszJ2B0a("nlclassifier", feature7);
        gU39Hcg.eszJ2B0a("tflite_dynamite", feature8);
        gU39Hcg.eszJ2B0a("barcode_ui", feature9);
        gU39Hcg.eszJ2B0a("smart_reply", feature10);
        eTQUrp = gU39Hcg.aXYSYCVY();
        com.google.android.gms.internal.mlkit_common.GU39Hcg gU39Hcg2 = new com.google.android.gms.internal.mlkit_common.GU39Hcg();
        gU39Hcg2.eszJ2B0a("com.google.android.gms.vision.barcode", feature);
        gU39Hcg2.eszJ2B0a("com.google.android.gms.vision.custom.ica", feature2);
        gU39Hcg2.eszJ2B0a("com.google.android.gms.vision.face", feature3);
        gU39Hcg2.eszJ2B0a("com.google.android.gms.vision.ica", feature4);
        gU39Hcg2.eszJ2B0a("com.google.android.gms.vision.ocr", feature5);
        gU39Hcg2.eszJ2B0a("com.google.android.gms.mlkit.langid", feature6);
        gU39Hcg2.eszJ2B0a("com.google.android.gms.mlkit.nlclassifier", feature7);
        gU39Hcg2.eszJ2B0a("com.google.android.gms.tflite_dynamite", feature8);
        gU39Hcg2.eszJ2B0a("com.google.android.gms.mlkit_smartreply", feature10);
        nyeBEo = gU39Hcg2.aXYSYCVY();
    }

    public static boolean aXYSYCVY(Context context, final Feature[] featureArr) {
        try {
            return ((ModuleAvailabilityResponse) a4dh7ol.Lx1jI.eszJ2B0a(xfksue.AAnYcst.eszJ2B0a(context).ivfTYNl(new com.google.android.gms.common.api.XbU7b() { // from class: B0.AliKj1I
                @Override // com.google.android.gms.common.api.XbU7b
                public final Feature[] eszJ2B0a() {
                    Feature[] featureArr2 = Bv3FS.eszJ2B0a;
                    return featureArr;
                }
            }).ivfTYNl(new OnFailureListener() { // from class: B0.ItX6BnZf
                @Override // com.google.android.gms.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                }
            }))).qLLw0g();
        } catch (InterruptedException | ExecutionException unused) {
            return false;
        }
    }

    public static void eLbhX59K(Context context, String str) {
        zDWsfFRp(context, com.google.android.gms.internal.mlkit_common.XbU7b.zzh(str));
    }

    public static boolean eszJ2B0a(Context context, List list) throws Throwable {
        if (uchv3v.XbU7b.oZ7qYn().aXYSYCVY(context) >= 221500000) {
            return aXYSYCVY(context, osx7Pl0E(nyeBEo, list));
        }
        try {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                DynamiteModule.ivfTYNl(context, DynamiteModule.aXYSYCVY, (String) it2.next());
            }
            return true;
        } catch (DynamiteModule.MY3jR unused) {
            return false;
        }
    }

    public static void ivfTYNl(Context context, final Feature[] featureArr) {
        xfksue.AAnYcst.eszJ2B0a(context).oZ7qYn(xfksue.LNd998w.zDWsfFRp().eszJ2B0a(new com.google.android.gms.common.api.XbU7b() { // from class: B0.IMpOqqn
            @Override // com.google.android.gms.common.api.XbU7b
            public final Feature[] eszJ2B0a() {
                Feature[] featureArr2 = Bv3FS.eszJ2B0a;
                return featureArr;
            }
        }).aXYSYCVY()).ivfTYNl(new OnFailureListener() { // from class: B0.PGzD6265
            @Override // com.google.android.gms.tasks.OnFailureListener
            public final void onFailure(Exception exc) {
            }
        });
    }

    public static Feature[] osx7Pl0E(Map map, List list) {
        Feature[] featureArr = new Feature[list.size()];
        for (int i10 = 0; i10 < list.size(); i10++) {
            featureArr[i10] = (Feature) f5zilcb.VVpVRy.uTIfLNK0((Feature) map.get(list.get(i10)));
        }
        return featureArr;
    }

    public static void zDWsfFRp(Context context, List list) {
        if (uchv3v.XbU7b.oZ7qYn().aXYSYCVY(context) >= 221500000) {
            ivfTYNl(context, osx7Pl0E(eTQUrp, list));
            return;
        }
        Intent intent = new Intent();
        intent.setClassName("com.google.android.gms", "com.google.android.gms.vision.DependencyBroadcastReceiverProxy");
        intent.setAction("com.google.android.gms.vision.DEPENDENCY");
        intent.putExtra("com.google.android.gms.vision.DEPENDENCIES", TextUtils.join(",", list));
        intent.putExtra("requester_app_package", context.getApplicationInfo().packageName);
        context.sendBroadcast(intent);
    }
}
