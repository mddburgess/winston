//package ca.metricalsky.winston.web;
//
//import ca.metricalsky.winston.config.properties.VideosApiConfig;
//import ca.metricalsky.winston.dao.VideoDataService;
//import ca.metricalsky.winston.database.service.ChannelDataService;
//import ca.metricalsky.winston.exception.ErrorCode;
//import ca.metricalsky.winston.exception.WinstonException;
//import ca.metricalsky.winston.mappers.api.VideoMapper;
//import ca.metricalsky.winston.test.annotations.ControllerTest;
//import ca.metricalsky.winston.test.faker.WinstonFaker;
//import org.junit.jupiter.api.Test;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.context.properties.EnableConfigurationProperties;
//import org.springframework.data.domain.PageRequest;
//import org.springframework.http.HttpStatus;
//import org.springframework.test.context.bean.override.mockito.MockitoBean;
//import org.springframework.test.web.servlet.MockMvc;
//
//import java.util.List;
//import java.util.Optional;
//
//import static org.hamcrest.Matchers.hasSize;
//import static org.mockito.Mockito.verifyNoInteractions;
//import static org.mockito.Mockito.when;
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
//
//@ControllerTest(VideoController.class)
//@EnableConfigurationProperties(VideosApiConfig.class)
//class VideoControllerTest {
//
//    private static final WinstonFaker faker = new WinstonFaker();
//
//    @Autowired
//    private MockMvc mvc;
//
//    @MockitoBean
//    private ChannelDataService channelDataService;
//    @MockitoBean
//    private VideoDataService videoDataService;
//    @MockitoBean
//    private ca.metricalsky.winston.database.service.VideoDataService videoDataService2;
//    @MockitoBean
//    private VideoMapper videoMapper;
//
//    @Test
//    void listVideos() throws Exception {
//        var channelHandle = faker.youtube().channel().handle();
//        var channelId = faker.youtube().channel().id();
//        var video = faker.video().dto(channelHandle);
//
//        when(channelDataService.getChannelIdByHandle(channelHandle))
//                .thenReturn(channelId);
//        when(videoDataService2.countVideosByChannelId(channelId))
//                .thenReturn(1);
//        when(videoDataService.listVideosByChannelId(channelId, PageRequest.of(0, 10)))
//                .thenReturn(List.of(video));
//
//        mvc.perform(get("/api/v1/channels/{handle}/videos", channelHandle)).andExpectAll(
//                status().isOk(),
//                jsonPath("$.channel_handle").value(channelHandle),
//                jsonPath("$.results.page_count").value(1),
//                jsonPath("$.results.total_count").value(1),
//                jsonPath("$.videos", hasSize(1)),
//                jsonPath("$.videos[0].id").value(video.getId())
//        );
//    }
//
//    @Test
//    void listVideos_noResults() throws Exception {
//        var channelHandle = faker.youtube().channel().handle();
//        var channelId = faker.youtube().channel().id();
//
//        when(channelDataService.getChannelIdByHandle(channelHandle))
//                .thenReturn(channelId);
//        when(videoDataService2.countVideosByChannelId(channelId))
//                .thenReturn(0);
//        when(videoDataService.listVideosByChannelId(channelId, PageRequest.of(0, 10)))
//                .thenReturn(List.of());
//
//        mvc.perform(get("/api/v1/channels/{handle}/videos", channelHandle)).andExpectAll(
//                status().isOk(),
//                jsonPath("$.channel_handle").value(channelHandle),
//                jsonPath("$.results.page_count").value(0),
//                jsonPath("$.results.total_count").value(0),
//                jsonPath("$.videos", hasSize(0))
//        );
//    }
//
//    @Test
//    void listVideos_channelNotFound() throws Exception {
//        var channelHandle = faker.youtube().channel().handle();
//
//        when(channelDataService.getChannelIdByHandle(channelHandle))
//                .thenReturn(null);
//
//        mvc.perform(get("/api/v1/channels/{handle}/videos", channelHandle)).andExpectAll(
//                status().isNotFound(),
//                jsonPath("$.title").value(HttpStatus.NOT_FOUND.getReasonPhrase()),
//                jsonPath("$.status").value(HttpStatus.NOT_FOUND.value()),
//                jsonPath("$.detail").value(ErrorCode.CHANNEL_NOT_FOUND.getDetail())
//        );
//
//        verifyNoInteractions(videoDataService);
//    }
//
//    @Test
//    void getVideo() throws Exception {
//        var video = faker.video().dto();
//
//        when(videoDataService.findVideoById(video.getId()))
//                .thenReturn(Optional.of(video));
//
//        mvc.perform(get("/api/v1/videos/{id}", video.getId())).andExpectAll(
//                status().isOk(),
//                jsonPath("$.id").value(video.getId())
//        );
//    }
//
//    @Test
//    void getVideo_notFound() throws Exception {
//        var videoId = faker.youtube().video().id();
//
//        when(videoDataService.findVideoById(videoId))
//                .thenThrow(new WinstonException(ErrorCode.VIDEO_NOT_FOUND));
//
//        mvc.perform(get("/api/v1/videos/{id}", videoId)).andExpectAll(
//                status().isNotFound(),
//                jsonPath("$.title").value(HttpStatus.NOT_FOUND.getReasonPhrase()),
//                jsonPath("$.status").value(HttpStatus.NOT_FOUND.value()),
//                jsonPath("$.detail").value(ErrorCode.VIDEO_NOT_FOUND.getDetail())
//        );
//    }
//}
