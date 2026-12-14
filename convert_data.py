"""This python files turns our raw Json data (which cant be read by java) into data/SP2027.txt, a text file that our java code can read. 

Each line correlates with one section, and each field is seperated by tabs in the following order:
department, course number, suffix, campus, section number, instructors,
areas, time slots, title. Instructors, areas and time slots are lists,
so their items are separated by semicolons (this is all from the JSON file that comes from the hyperschedule api). 
"""

import json

#read the json
with open("data/SP2027.json") as f:
    sections = json.load(f)


def course_id(section):
    code = section["course"]["code"]
    return code["department"] + " " + str(code["courseNumber"]) + code["suffix"] + " " + code["affiliation"]


# sort the sections by course id, so the courses come out in alphabetical order
sections.sort(key=course_id)

with open("data/SP2027.txt", "w") as out:
    for section in sections:
        code = section["course"]["code"]

        instructors = []
        for instructor in section["instructors"]:
            instructors.append(instructor["name"])

        # one time slot per day, like "T 13:15". A start time of 0 means it isn't scheduled yet
        time_slots = []
        for meeting in section["schedules"]:
            start = meeting["startTime"]
            if start == 0:
                continue
            hours = start // 3600
            minutes = start % 3600 // 60
            for day in meeting["days"]:
                time_slots.append(day + " " + str(hours) + ":" + str(minutes).zfill(2))

        fields = [
            code["department"],
            str(code["courseNumber"]),
            code["suffix"],
            code["affiliation"],
            str(section["identifier"]["sectionNumber"]),
            ";".join(instructors),
            ";".join(section["courseAreas"]),
            ";".join(time_slots),
            section["course"]["title"],
        ]
        out.write("\t".join(fields) + "\n")

print("Saved JSON data to data/SP2027.txt")