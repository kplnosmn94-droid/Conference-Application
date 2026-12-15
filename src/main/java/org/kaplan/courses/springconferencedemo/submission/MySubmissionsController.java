package org.kaplan.courses.springconferencedemo.submission;

import org.kaplan.courses.springconferencedemo.conference.Conference;
import org.kaplan.courses.springconferencedemo.conference.Conferences;
import org.kaplan.courses.springconferencedemo.speaker.SignedInSpeaker;
import org.kaplan.courses.springconferencedemo.speaker.Speaker;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
class MySubmissionsController {

    private final Conferences conferences;

    private final SignedInSpeaker signedIn;

    private final SubmissionRepository submissions;

    MySubmissionsController(Conferences conferences, SignedInSpeaker signedIn, SubmissionRepository submissions) {
        this.conferences = conferences;
        this.signedIn = signedIn;
        this.submissions = submissions;
    }

    @GetMapping("/my/submissions")
    String mySubmissions(Model model) {
        Conference conference = conferences.current();
        Speaker me = signedIn.get();
        model.addAttribute("conference", conference);
        model.addAttribute("me", me);
        model.addAttribute("submissions", submissions.findByConferenceIdAndSpeakerIdOrderBySubmittedAtDesc(conference.requireId(), me.requireId()));
        return "pages/my-submissions";
    }

}
