package ca.metricalsky.winston.web;

import ca.metricalsky.winston.api.AuthorsApi;
import ca.metricalsky.winston.api.model.AuthorChannelSummary;
import ca.metricalsky.winston.api.model.AuthorVideoSummary;
import ca.metricalsky.winston.api.model.GetAuthorResponse;
import ca.metricalsky.winston.api.model.ListAuthorsResponse;
import ca.metricalsky.winston.api.model.ListVideosResponseResults;
import ca.metricalsky.winston.api.model.PatchOperation;
import ca.metricalsky.winston.config.properties.AuthorsApiConfig;
import ca.metricalsky.winston.dao.AuthorDataService;
import ca.metricalsky.winston.database.service.VideoDataService;
import ca.metricalsky.winston.exception.ErrorCode;
import ca.metricalsky.winston.exception.WinstonException;
import ca.metricalsky.winston.mappers.api.VideoMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

import static org.apache.commons.lang3.ObjectUtils.defaultIfNull;

@RestController
@RequiredArgsConstructor
public class AuthorController implements AuthorsApi {

    private final AuthorDataService authorDataService;
    private final VideoDataService videoDataService;
    private final VideoMapper videoMapper;
    private final AuthorsApiConfig config;

    @Override
    public ResponseEntity<ListAuthorsResponse> listAuthors(String search, Integer page, Integer size) {
        var pageRequest = PageRequest.of(defaultIfNull(page, 0), defaultIfNull(size, config.getDefaultPageSize()));

        var totalCount = (int) authorDataService.countAuthors(search);
        var authors = authorDataService.searchAuthors(search, pageRequest);

        var response = new ListAuthorsResponse()
                .results(new ListVideosResponseResults()
                        .pageCount(authors.size())
                        .totalCount(totalCount))
                .authors(authors);

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<GetAuthorResponse> getAuthor(String handle) {
        var author = authorDataService.findAuthorByHandle(handle)
                .orElseThrow(() -> new WinstonException(ErrorCode.AUTHOR_NOT_FOUND));
        var videos = videoDataService.getVideosByAuthorHandle(handle)
                .stream()
                .map(videoMapper::toVideo)
                .toList();
        var response = new GetAuthorResponse()
                .author(author)
                .videos(videos);

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<AuthorChannelSummary> getAuthorChannelSummary(String handle) {
        var authorChannels = authorDataService.findAuthorChannelsByHandle(handle);
        var response = new AuthorChannelSummary()
                .channels(authorChannels);

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<AuthorVideoSummary> getAuthorVideoSummary(String handle) {
        var authorVideos = authorDataService.findAuthorVideosByHandle(handle);
        var response = new AuthorVideoSummary()
                .videos(authorVideos);

        return ResponseEntity.ok(response);
    }

    @Override
    public ResponseEntity<GetAuthorResponse> patchAuthor(
            String handle,
            List<PatchOperation> patchOperations
    ) {
        var patchedAuthor = authorDataService.patchAuthor(handle, patchOperations);

        var getAuthorResponse = new GetAuthorResponse()
                .author(patchedAuthor);
        return ResponseEntity.ok(getAuthorResponse);
    }
}
