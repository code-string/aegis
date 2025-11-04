package io.github.codestring.aegis.adapter.out.persistence;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AegisUserEntity {
    private String id;
    private String email;
    private String givenName;
    private String familyName;
    private boolean emailVerified;
    private String username;
}
