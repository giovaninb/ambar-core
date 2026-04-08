package com.ambar.core.sharelinks.api;

import com.ambar.core.sharelinks.application.CreateShareLinkUseCase;
import com.ambar.core.sharelinks.application.ListShareLinksUseCase;
import com.ambar.core.sharelinks.application.ResolveShareLinkUseCase;
import com.ambar.core.sharelinks.application.RevokeShareLinkUseCase;
import jakarta.validation.Valid;
import java.net.URI;
import java.time.Clock;
import java.util.List;
import java.util.UUID;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(produces = MediaType.APPLICATION_JSON_VALUE)
public class ShareLinkController {

    private final CreateShareLinkUseCase createShareLink;
    private final ListShareLinksUseCase listShareLinks;
    private final RevokeShareLinkUseCase revokeShareLink;
    private final ResolveShareLinkUseCase resolveShareLink;
    private final Clock clock;

    public ShareLinkController(
            CreateShareLinkUseCase createShareLink,
            ListShareLinksUseCase listShareLinks,
            RevokeShareLinkUseCase revokeShareLink,
            ResolveShareLinkUseCase resolveShareLink,
            Clock clock) {
        this.createShareLink = createShareLink;
        this.listShareLinks = listShareLinks;
        this.revokeShareLink = revokeShareLink;
        this.resolveShareLink = resolveShareLink;
        this.clock = clock;
    }

    @PostMapping(value = "/api/share-links", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ShareLinkResponse> create(
            @Valid @RequestBody CreateShareLinkRequest body, @AuthenticationPrincipal Jwt jwt) {
        var link = createShareLink.execute(jwt.getSubject(), body.getResourceType(), body.getResourceId(), body.getExpiresAt());
        var response = ShareLinkResponse.from(link, clock.instant());
        return ResponseEntity.created(URI.create("/api/share-links/" + response.id())).body(response);
    }

    @GetMapping("/api/share-links")
    public List<ShareLinkResponse> list(@AuthenticationPrincipal Jwt jwt) {
        var now = clock.instant();
        return listShareLinks.execute(jwt.getSubject()).stream().map(link -> ShareLinkResponse.from(link, now)).toList();
    }

    @PostMapping("/api/share-links/{id}/revoke")
    public ShareLinkResponse revoke(@PathVariable UUID id, @AuthenticationPrincipal Jwt jwt) {
        var revoked = revokeShareLink.execute(jwt.getSubject(), id);
        return ShareLinkResponse.from(revoked, clock.instant());
    }

    @GetMapping("/api/share/{token}")
    public ShareLinkResolvedResponse resolve(@PathVariable String token) {
        return ShareLinkResolvedResponse.from(resolveShareLink.execute(token));
    }
}
