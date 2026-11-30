package com.github.mictaege.arete;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Repeatable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

/**
 * Links a specification or any nested part (feature, description, scenario, journey)
 * to an external reference, e.g. a requirement, user story or issue of a tracking system.
 *
 * <p>References declared on a container (spec, feature, description) also apply to all
 * nested parts, so a reference on a spec covers all its scenarios and journeys.
 */
@Target({ElementType.TYPE, ElementType.ANNOTATION_TYPE})
@Retention(RetentionPolicy.RUNTIME)
@Repeatable(Refs.class)
@Documented
public @interface Ref {

    /** The reference id, e.g. "PROJ-123". Defaults to empty so composed annotations like {@code @GithubRef} can be meta-annotated with {@code @Ref}. */
    String value() default "";

    /** An optional URL pattern of the reference. A {@code {0}} placeholder is replaced by the {@code value}; without a placeholder the url is used as a prefix and the {@code value} is appended. */
    String url() default "";

    String project() default "";

    /** The delimiter used to join {@code project} and {@code value} when rendering a full ref label, e.g. {@code "-"} yields {@code "PROJ-123"}. */
    String delimiter() default "-";

}
