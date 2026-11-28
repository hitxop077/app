package p750yn;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import net.one97.paytm.smssdk.JQAVH;
import net.one97.paytm.smssdk.communicators.SmsClassifierCommunicator;
import p146en.MY3jR;
import p482pn.Payload;
import p779zn.SmsClassification;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes6.dex */
public final class AAnYcst implements MY3jR {
    public final String eszJ2B0a = "MlClassifier";

    @Override // p750yn.MY3jR
    public List aXYSYCVY(List smsList) {
        Intrinsics.checkNotNullParameter(smsList, "smsList");
        SmsClassifierCommunicator smsClassifierCommunicatorRtsRj = JQAVH.eszJ2B0a.rtsRj();
        List<SmsClassification> listClassifySms = smsClassifierCommunicatorRtsRj != null ? smsClassifierCommunicatorRtsRj.classifySms(smsList) : null;
        List list = smsList;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            arrayList.add(eLbhX59K((Payload) obj, listClassifySms != null ? listClassifySms.get(i10) : null));
            i10 = i11;
        }
        return arrayList;
    }

    public final MY3jR eLbhX59K(Payload payload, SmsClassification smsClassification) {
        MY3jR mY3jR = new MY3jR(payload.getIdDeviceSmsDb(), payload.getSmsBody(), payload.getSmsDateTime(), payload.getSmsSenderID(), payload.getSmsReceiver(), payload.getSmsOperator(), payload.getSmsRecSubId(), payload.getSmsId(), smsClassification != null ? smsClassification.getProbabilities() : null, smsClassification != null ? Integer.valueOf(smsClassification.getPredictedClass()) : null, smsClassification != null ? Integer.valueOf(smsClassification.getModelVersion()) : null, smsClassification != null ? Integer.valueOf(smsClassification.getVocabVersion()) : null);
        mY3jR.toString();
        return mY3jR;
    }

    @Override // p750yn.MY3jR
    public boolean eszJ2B0a() {
        RFQ3AA8 rfq3aa8 = RFQ3AA8.eszJ2B0a;
        return rfq3aa8.aXYSYCVY() && rfq3aa8.eszJ2B0a() && JQAVH.eszJ2B0a.rtsRj() != null && rfq3aa8.eLbhX59K();
    }
}
