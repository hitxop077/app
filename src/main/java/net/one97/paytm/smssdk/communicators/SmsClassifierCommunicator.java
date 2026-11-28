package net.one97.paytm.smssdk.communicators;

import java.util.List;
import kotlin.Metadata;
import p482pn.Payload;
import p779zn.SmsClassification;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes8.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J'\u0010\f\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\b2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH&¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lnet/one97/paytm/smssdk/communicators/SmsClassifierCommunicator;", "", "", "downloadParserDependencies", "()V", "", "isModelAndVocabAvailable", "()Z", "", "Lpn/HicDZW;", "sms", "Lzn/MY3jR;", "classifySms", "(Ljava/util/List;)Ljava/util/List;", "smssdk_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
public interface SmsClassifierCommunicator {
    List<SmsClassification> classifySms(List<Payload> sms);

    void downloadParserDependencies();

    boolean isModelAndVocabAvailable();
}
