package backend.academy.bot;

public enum ChatState {
    DEFAULT,
    TRACK_AWAITING_URL,
    UNTRACK_AWAITING_URL,
    AWAITING_FILTERS,
    AWAITING_TAGS
}
