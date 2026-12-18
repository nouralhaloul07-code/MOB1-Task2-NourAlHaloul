package com.example.courseslist;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.courseslist.databinding.CourseItemBinding;

import java.util.ArrayList;

public class CourseAdapter extends RecyclerView.Adapter<CourseAdapter.CourseViewHolder> {
    Context context;
    ArrayList<Course> courseList;

    public CourseAdapter(Context context, ArrayList<Course> courseList) {
        this.context = context;
        this.courseList = courseList;
    }

    @NonNull
    @Override
    public CourseViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        CourseItemBinding itemBinding = CourseItemBinding.inflate(LayoutInflater.from(context), parent, false);
        return new CourseViewHolder(itemBinding);
    }

    @Override
    public void onBindViewHolder(@NonNull CourseViewHolder holder, int position) {
        Course course = courseList.get(position);
        holder.itemBinding.imageCourse.setImageResource(course.getImageResId());
        holder.itemBinding.textCourseName.setText(course.getName());
        holder.itemBinding.textAvailableCourses.setText(
                context.getString(R.string.available_courses, course.getAvailableCourses()));
    }

    @Override
    public int getItemCount() {
        return courseList.size();
    }

    public static class CourseViewHolder extends RecyclerView.ViewHolder {
        private final CourseItemBinding itemBinding;

        public CourseViewHolder(CourseItemBinding itemBinding) {
            super(itemBinding.getRoot());
            this.itemBinding = itemBinding;
        }
    }
}
