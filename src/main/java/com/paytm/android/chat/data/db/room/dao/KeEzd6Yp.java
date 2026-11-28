package com.paytm.android.chat.data.db.room.dao;

import com.paytm.android.chat.data.models.UserRole;
import java.util.List;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: Obfuscated */
/* JADX INFO: loaded from: classes9.dex */
public interface KeEzd6Yp {

    /* JADX INFO: compiled from: Obfuscated */
    public static final class MY3jR {
        public static /* synthetic */ Object eszJ2B0a(KeEzd6Yp keEzd6Yp, String str, UserRole userRole, Continuation continuation, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getAdminUsersForChannel");
            }
            if ((i10 & 2) != 0) {
                userRole = UserRole.ADMIN;
            }
            return keEzd6Yp.eLbhX59K(str, userRole, continuation);
        }
    }

    Object aXYSYCVY(Continuation continuation);

    Object eLbhX59K(String str, UserRole userRole, Continuation continuation);

    Object eszJ2B0a(String str, Continuation continuation);

    Object zDWsfFRp(List list, Continuation continuation);
}
