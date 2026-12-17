package edu.caams.application.auth;
import edu.caams.domain.account.Role;
import edu.caams.domain.shared.BusinessException;
import java.util.Objects;
/** A 负责正式认证装配；M0 仅由 bootstrap/测试构造模拟身份。 */
public record SessionContext(long actorId, Role role) {
    public SessionContext { if(actorId <= 0) throw new IllegalArgumentException("actorId"); Objects.requireNonNull(role); }
    public void require(Role expected) { if(role != expected) throw new BusinessException("FORBIDDEN", "当前身份无权执行该操作"); }
}
