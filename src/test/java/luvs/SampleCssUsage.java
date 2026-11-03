package luvs;

import static luvml.A.*;
import static luvml.E.*;
import static luvs.CssRules.*;
import static luvs.HtmlTag.*;
import static luvs.P.*;
import static luvs.Selector.*;
import static luvs.V.*;
import static luvs.SampleCls.*;

import luvml.o.HtmlRenderer;

public class SampleCssUsage {

    public static void main(String[] args) {

        var myStyles = rules(
            body.____(
                font_family("Arial", "sans-serif"),
                margin(ZERO),
                padding(ZERO),
                background_color("#f0f0f0")),
            container.____(
                width(percent(80)),
                margin(px(20), AUTO),
                padding(px(20)),
                border(px(1), SOLID, "#ccc"),
                background_color("white")),
            container.descendant(h1).____(color("#333")),
            selector(grouping(a.hover(), a.focus())).____(
                color("red"),
                text_decoration("underline")));

        var document = html(
            head(
                title("LuvS CSS DSL Demo"),
                style(myStyles)),
            body(
                div(
                    class_(container),
                    h1("Welcome to the LuvS CSS DSL!"),
                    p(
                        styleAttr(color("green"), font_weight("bold"), padding(em(0.5))),
                        "This paragraph has type-safe inline styles."),
                    p("This is a link: ", a(href("#"), "Hover or focus me!")))));

        System.out.println(HtmlRenderer.asFormattedString(document));
    }
}

enum SampleCls implements CssClass { container }
