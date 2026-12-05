//package ca.metricalsky.winston.service.fetch.action;
//
//import ca.metricalsky.winston.database.entity.fetch.FetchActionEntity;
//import ca.metricalsky.winston.database.service.ChannelDataService;
//import ca.metricalsky.winston.service.YouTubeService;
//import ca.metricalsky.winston.test.annotations.UnitTest;
//import ca.metricalsky.winston.test.faker.WinstonFaker;
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//import org.mockito.InjectMocks;
//import org.mockito.Mock;
//import org.springframework.core.convert.ConversionService;
//
//import java.util.Collections;
//
//import static org.assertj.core.api.Assertions.assertThat;
//import static org.mockito.ArgumentMatchers.anyList;
//import static org.mockito.ArgumentMatchers.anyLong;
//import static org.mockito.Mockito.never;
//import static org.mockito.Mockito.verify;
//import static org.mockito.Mockito.verifyNoInteractions;
//import static org.mockito.Mockito.when;
//
//@UnitTest
//class FetchVideosFromActivitiesActionTest {
//
//    private static final WinstonFaker faker = new WinstonFaker();
//
//    @InjectMocks
//    private FetchVideosFromActivitiesAction fetchVideosFromActivitiesAction;
//
//    @Mock
//    private ChannelDataService channelDataService;
//    @Mock
//    private ConversionService conversionService;
//    @Mock
//    private VideoDataService videoDataService;
//    @Mock
//    private YouTubeService youTubeService;
//
//    private FetchActionEntity fetchAction;
//
//    @BeforeEach
//    void beforeEach() {
//        var fetchRequest = faker.database().fetchRequest().minimalEntity();
//        var fetchOperation = faker.database().fetchOperation().videos(fetchRequest);
//        fetchAction = faker.database().fetchAction().videos(fetchOperation);
//        fetchAction.setId(1L);
//    }
//
//    @Test
//    void fetch_emptyResponse() {
//        var activityListResponse = faker.youtube().response().activityList().emptyPage();
//        when(youTubeService.getActivities(fetchAction))
//                .thenReturn(activityListResponse);
//
//        var fetchResult = fetchVideosFromActivitiesAction.fetch(fetchAction);
//
//        assertThat(fetchResult)
//                .as("fetchResult")
//                .hasFieldOrPropertyWithValue("actionType", fetchAction.getActionType())
//                .hasFieldOrPropertyWithValue("objectId", fetchAction.getObjectId())
//                .hasFieldOrPropertyWithValue("items", Collections.emptyList())
//                .hasFieldOrPropertyWithValue("nextFetchAction", null);
//
//        verify(youTubeService, never()).getVideos(anyLong(), anyList());
//        verifyNoInteractions(channelDataService, videoDataService);
//    }
//
//    @Test
//    void fetch_firstPage() {
//        var activityListResponse = faker.youtube().response().activityList().firstPage();
//        when(youTubeService.getActivities(fetchAction))
//                .thenReturn(activityListResponse);
//
//        var fetchResult = fetchVideosFromActivitiesAction.fetch(fetchAction);
//
//        assertThat(fetchResult)
//                .as("fetchResult")
//                .hasFieldOrPropertyWithValue("actionType", fetchAction.getActionType())
//                .hasFieldOrPropertyWithValue("objectId", fetchAction.getObjectId())
//                .hasFieldOrPropertyWithValue("items", Collections.emptyList());
//        assertThat(fetchResult.nextFetchAction())
//                .as("fetchResult.nextFetchAction")
//                .hasFieldOrPropertyWithValue("fetchOperationId", fetchAction.getFetchOperationId())
//                .hasFieldOrPropertyWithValue("actionType", fetchAction.getActionType())
//                .hasFieldOrPropertyWithValue("objectId", fetchAction.getObjectId());
//    }
//}
