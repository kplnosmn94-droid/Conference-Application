@import org.kaplan.courses.springconferencedemo.schedule.Lineup.SpeakerCard
@import java.util.List
@param List<SpeakerCard> speakers
@template.layout.page(title = "Speakers · KaplanConf", active = "speakers", content = @`
<main class="wrap">
    <div class="page-head single">
        <div>
            <h1>Speakers</h1>
            <p class="lede">${speakers.size()} people on the schedule, across ${org.kaplan.courses.springconferencedemo.submission.Track.values().length} tracks.</p>
        </div>
    </div>
    <div class="speakers lineup">
        @for(var card : speakers)
            @template.tags.speakerCard(card = card)
        @endfor
    </div>
</main>
`)
