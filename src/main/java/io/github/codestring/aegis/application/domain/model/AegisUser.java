package io.github.codestring.aegis.application.domain.model;

import com.fasterxml.jackson.annotation.JsonAlias;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Builder
public class AegisUser {
    private String id;
    private String name;
    private String picture;
    private String email;
    private String username;
    @JsonAlias({"firstName", "given_name"})
    private String givenName;
    @JsonAlias({"lastName", "family_name"})
    private String familyName;
    @JsonAlias({"email_verified", "verified_email"})
    private boolean emailVerified;

}
